B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Service
Version=13.4
@EndOfDesignText@
#Region  Service Attributes 
	#StartAtBoot: False
	#StartCommandReturnValue: android.app.Service.START_STICKY
#End Region

Sub Process_Globals
	Dim PWS As PhoneWakeState
	Dim GPSNotificacion As Notification
	Dim FusedLocationProvider1 As FusedLocationProvider
	Private LocationRequest1 As LocationRequest
End Sub

Sub Service_Create
	Service.AutomaticForegroundMode = Service.AUTOMATIC_FOREGROUND_NEVER
	Log("GPSService -> Service Create")
	PWS.PartialLock
	
	FusedLocationProvider1.Initialize("FusedLocationProvider1")
	
	LocationRequest1.Initialize
	LocationRequest1.SetInterval(1000)
	LocationRequest1.SetPriority(LocationRequest1.Priority.PRIORITY_HIGH_ACCURACY)
	LocationRequest1.SetSmallestDisplacement(1)
	
	' SOLO inicializar, NO configurar notificación aquí
	'GPSNotificacion.Initialize
End Sub

Sub Service_Start (StartingIntent As Intent)
	Try
		CreateNotification
		Service.StartForeground(1, GPSNotificacion)
	Catch
		Log("Error en notificación foreground: " & LastException.Message)
	End Try
	
	Starter.GlbGPSEnProceso = True
	NotificarMainPage("Servicio GPS iniciado")
	
	EjecutarTomaGPSDesdeServicio
	ProgramarProximaEjecucionDesdeServicio
End Sub

Sub CreateNotification
	' Crear notificación COMPLETA de una vez
	GPSNotificacion.Initialize
	GPSNotificacion.Icon = "icon"
	'GPSNotificacion.AutoCancel = False
	'GPSNotificacion.OnGoingEvent = True
	GPSNotificacion.SetInfo("GPS Service", "Monitoreo activo", "")
End Sub

Sub EjecutarTomaGPSDesdeServicio
	Log("GPSService - Conectando FusedLocationProvider...")
	Try
		FusedLocationProvider1.Connect
	Catch
		Log("GPSService - Error conectando: " & LastException.Message)
		ProgramarReintento
	End Try
End Sub

Sub FusedLocationProvider1_ConnectionSuccess
	Log("GPSService - FusedLocationProvider conectado")
	FusedLocationProvider1.RequestLocationUpdates(LocationRequest1)
End Sub

Sub FusedLocationProvider1_LocationChanged(Location1 As Location)
	If Starter.GlbGPSEnProceso Then
		Dim mensaje As String = "Ubicación: " & NumberFormat2(Location1.Latitude, 1, 6, 6, False) & ", " & NumberFormat2(Location1.Longitude, 1, 6, 6, False)
		Log("GPSService - " & mensaje)
		
		NotificarMainPage(mensaje)
		ProcesarUbicacionDesdeServicio(Location1)
		
		' Desconectar después de obtener ubicación
		FusedLocationProvider1.Disconnect
		ProgramarProximaEjecucionDesdeServicio
	End If
End Sub

Sub ProcesarUbicacionDesdeServicio(Location1 As Location)
	Try
		Starter.GlbGPSLatitud = Location1.Latitude
		Starter.GlbGPSLongitud = Location1.Longitude
		Starter.GLBGPSAltitud = Location1.Altitude
		Starter.GlbGPSDistancia = Calcular_Distancia_DesdeServicio(Location1.Latitude, Location1.Longitude)
		Starter.GlbGPSFecha = Rutinas.Get_Format_Date(DateTime.Now, Starter.SysFormatoFecha)
		
		Rutinas.Write_GPS(Location1.Latitude, Location1.Longitude, Starter.GlbGPSDistancia, _
						 Location1.Bearing, Location1.Speed, Location1.Altitude, _
						 Location1.Accuracy, "A")
						 
		Log("GPSService - Ubicación guardada")
		
	Catch
		Log("GPSService - Error procesando ubicación: " & LastException.Message)
	End Try
End Sub

Sub Calcular_Distancia_DesdeServicio (PLatitud As Double, PLongitud As Double) As Int
	Dim lcDistancia As Int
	Dim lcLocation1, lcLocation2 As Location
	lcLocation1.Initialize
	lcLocation2.Initialize
	lcDistancia = 0
	
	If Starter.W_Latitud = 0 Or Starter.W_Longitud = 0 Then
		lcDistancia = 0
	Else
		lcLocation1.Latitude = PLatitud
		lcLocation1.Longitude = PLongitud
		lcLocation2.Latitude = Starter.W_Latitud
		lcLocation2.Longitude = Starter.W_Longitud
		lcDistancia = lcLocation1.DistanceTo(lcLocation2)
	End If
	Return lcDistancia
End Sub

Sub ProgramarProximaEjecucionDesdeServicio
	If Starter.SysGPSRuta = "S" Then
		Dim lcNextStart As Long
		
		If DateTime.GetHour(DateTime.Now) < Starter.SysGPSHoraFinal Then
			Try
				lcNextStart = DateTime.Now + (Starter.SysGPSRutaTiempo * DateTime.TicksPerMinute)
				StartServiceAt("GPSService", lcNextStart, False)
				Starter.FlagGPSCalendarizado = True
				Log("GPSService - Próxima ejecución: " & DateTime.Time(lcNextStart))
				NotificarMainPage("Próxima: " & DateTime.Time(lcNextStart))
			Catch
				Log("GPSService - Error en calendarización: " & LastException.Message)
				Starter.FlagGPSCalendarizado = False
			End Try
		Else
			Try
				lcNextStart = DateTime.Now
				lcNextStart = lcNextStart - (DateTime.GetHour(lcNextStart) * DateTime.TicksPerHour) - _
											(DateTime.GetMinute(lcNextStart) * DateTime.TicksPerMinute) - _
											(DateTime.GetSecond(lcNextStart) * DateTime.TicksPerSecond)
				lcNextStart = lcNextStart + DateTime.TicksPerDay + (Starter.SysGPSHoraInicio * DateTime.TicksPerHour)
				
				StartServiceAt("GPSService", lcNextStart, False)
				Starter.FlagGPSCalendarizado = True
				Log("GPSService - Programado para mañana: " & DateTime.Time(lcNextStart))
			Catch
				Log("GPSService - Error programando para mañana: " & LastException.Message)
				Starter.FlagGPSCalendarizado = False
			End Try
		End If
	End If
End Sub

Sub ProgramarReintento
	Dim reintentoTime As Long = DateTime.Now + (2 * DateTime.TicksPerMinute)
	StartServiceAt("GPSService", reintentoTime, False)
	NotificarMainPage("Reintentando en 2 minutos")
End Sub

Sub NotificarMainPage(mensaje As String)
	Try
		If B4XPages.MainPage.IsInitialized Then
			Dim page As Object = B4XPages.GetPage("MainPage")
			If page Is B4XMainPage Then
				Dim mainPage As B4XMainPage = page
				CallSubDelayed2(mainPage, "ActualizarLogDesdeServicio", mensaje)
			End If
		End If
	Catch
		' Si hay error, simplemente loguear y continuar
		Log("No se pudo notificar a MainPage: " & mensaje)
	End Try
End Sub

Sub Service_Destroy
	Starter.GlbGPSEnProceso = False
	PWS.ReleasePartialLock
	
	Try
		FusedLocationProvider1.Disconnect
	Catch
	End Try
	
	Service.StopForeground(1)
	Log("GPSService - Service_Destroy")
End Sub