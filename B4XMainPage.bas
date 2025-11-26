B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=9.85
@EndOfDesignText@
#Region Shared Files
#CustomBuildAction: folders ready, %WINDIR%\System32\Robocopy.exe,"..\..\Shared Files" "..\Files"
'Ctrl + click to sync files: ide://run?file=%WINDIR%\System32\Robocopy.exe&args=..\..\Shared+Files&args=..\Files&FilesSync=True

#End Region


'Ctrl + click to export as zip: ide://run?File=%B4X%\Zipper.jar&Args=%PROJECT_NAME%.zip

Sub Class_Globals
	Private Root As B4XView
	Private xui As XUI
	
	Private lblEstado As B4XView
	Private txtHoraInicio As B4XView
	Private lblProxima As B4XView
	Private txtHoraFin As B4XView
	Private txtIntervalo As B4XView
	Private btnIniciar As B4XView
	Private btnDetener As B4XView
	Private lvLogs As CustomListView
	Private lcNextStart As Long
	Private TimerVerificacion As Timer
End Sub

Public Sub Initialize
'	B4XPages.GetManager.LogEvents = True
End Sub

'This event will be called once, before the page becomes visible.
Private Sub B4XPage_Created (Root1 As B4XView)
	Root = Root1
	Root.LoadLayout("MainPage")
	
	InitializeComponents
End Sub

Sub InitializeComponents
	' Inicializar componentes GPS
    
	' Timer para verificar próxima ejecución
	TimerVerificacion.Initialize("TimerVerificacion", 30000) ' 30 segundos
    
	' Configurar ListView para logs
	lvLogs.AsView.Height = 160dip
	lvLogs.AsView.Width = 90%x
    
	' Cargar configuración por defecto
	txtHoraInicio.Text = 8
	txtHoraFin.Text = 18
	txtIntervalo.Text = 5
    
	' Limpiar estado anterior al iniciar
	lcNextStart = 0
	Starter.ProximaEjecucion = 0
    
	Log("Sistema inicializado y limpiado")
End Sub

Sub AddLog(mensaje As String)
	Dim timestamp As String = DateTime.Time(DateTime.Now)
	Dim textoParaUI As String = timestamp & " - " & mensaje
    Dim textoParaIDE As String = "GPS_SYSTEM: " & timestamp & " - " & mensaje
    
	' 1. mostrar en CustomListView (UI)
    lvLogs.AddTextItem(textoParaUI, "")
    
	' 2. mostrar en Logs del IDE
		Log(textoParaIDE)
	
	'3. Mantener máximo 500 logs en la UI
    'If lvLogs.Size > 500 Then
	'lvLogs.RemoveAt(0)
    'End If
    
	' 4. Auto-scroll al final en la UI
	lvLogs.JumpToItem(lvLogs.Size - 1)
End Sub

'You can see the list of page related events in the B4XPagesManager object. The event name is B4XPage.

Private Sub btnDetener_Click
	DetenerServicioGPS
End Sub

Private Sub btnIniciar_Click
	If CheckPermissions Then
		IniciarServicioGPS
	Else
		xui.MsgboxAsync("Se necesitan permisos de ubicación", "Permisos")
	End If
End Sub

Sub IniciarServicioGPS
	If CheckPermissions Then
		Log("=== INICIANDO SISTEMA GPS ===")
		Log("Permisos de ubicación: OK")
        
		' Guardar configuración
		Starter.SysGPSHoraInicio = txtHoraInicio.Text
		Starter.SysGPSHoraFinal = txtHoraFin.Text
		Starter.SysGPSRutaTiempo = txtIntervalo.Text
		Starter.SysGPSRuta = "S"
		Starter.GlbGPSEnProceso = True
		TimerVerificacion.Enabled = True
        
		Log("Configuración guardada - Hora: " & txtHoraInicio.Text & "-" & txtHoraFin.Text & ", Intervalo: " & txtIntervalo.Text & "min")
        
		' Programar primera ejecución
		ProgramarProximaEjecucion
        
		UpdateUI
		Log("SISTEMA GPS INICIADO CORRECTAMENTE")
	Else
		Log("ERROR: Permisos de ubicación denegados")
		xui.MsgboxAsync("Se necesitan permisos de ubicación", "Permisos")
	End If
End Sub

Sub DetenerServicioGPS
	Starter.GlbGPSEnProceso = False
	Starter.SysGPSRuta = "N" ' Desactivar calendarización
	TimerVerificacion.Enabled = False
    
	' Cancelar todas las alarmas pendientes
	CancelarAlarmasPendientes
    
	UpdateUI
	Log("Servicio GPS DETENIDO - Alarmas canceladas")
End Sub

Sub CancelarAlarmasPendientes
	Try
		' Simplemente detener el servicio - esto cancela las alarmas pendientes
		StopService(GPSService)
		AddLog("Servicio detenido - Alarmas canceladas")
	Catch
		AddLog("Error: " & LastException)
	End Try
End Sub


Sub ProgramarProximaEjecucion
	If Starter.SysGPSRuta = "S" Then
		Log("Programando próxima ejecución...")
        
		If DateTime.GetHour(DateTime.Now) < Starter.SysGPSHoraFinal Then
			Try
				AddLog("Dentro de horario laboral")
				lcNextStart = DateTime.Now + (Starter.SysGPSRutaTiempo * DateTime.TicksPerMinute)
                
				' Calendarizar próxima ejecución
				CalendarizarProximaEjecucion(lcNextStart)
				Starter.FlagGPSCalendarizado = True
                
				AddLog("Próxima ejecución: " & DateTime.Date(lcNextStart) & " " & DateTime.Time(lcNextStart))
				AddLog("Calendarización exitosa")
                
			Catch
				AddLog("ERROR en calendarización horario normal: " & LastException)
				AddLog("Mensaje: " & LastException.Message)
				Starter.FlagGPSCalendarizado = False
			End Try
		Else
			AddLog("Fuera de horario laboral - Programando para mañana")
            
			Try
				lcNextStart = DateTime.Now
				lcNextStart = lcNextStart - (DateTime.GetHour(lcNextStart) * DateTime.TicksPerHour) - _
                                            (DateTime.GetMinute(lcNextStart) * DateTime.TicksPerMinute) - _
                                            (DateTime.GetSecond(lcNextStart) * DateTime.TicksPerSecond)
                
				lcNextStart = lcNextStart + DateTime.TicksPerDay
				lcNextStart = lcNextStart + (Starter.SysGPSHoraInicio * DateTime.TicksPerHour)
                
				' Calendarizar próxima ejecución
				CalendarizarProximaEjecucion(lcNextStart)
				Starter.FlagGPSCalendarizado = True
				AddLog("Calendarización para mañana exitosa: " & DateTime.Time(lcNextStart))
                
			Catch
				AddLog("ERROR en calendarización mañana: " & LastException)
				AddLog("Mensaje: " & LastException.Message)
				Starter.FlagGPSCalendarizado = False
			End Try
		End If
	End If
End Sub

Sub CalendarizarProximaEjecucion(tiempo As Long)
	Try
		Log("Intentando calendarizar para: " & DateTime.Time(tiempo))
        
		' Verificar que el tiempo sea válido
		If tiempo <= DateTime.Now Then
			AddLog("AVISO: Tiempo en pasado, ajustando...")
			tiempo = DateTime.Now + 60000 ' 1 minuto en el futuro
		End If
        
		AddLog("Iniciando StartServiceAt...")
        
		'Probar usar True 
		StartServiceAt("gpsservice", tiempo, False)
        
		' Actualizar UI
		lblProxima.Text = DateTime.Time(tiempo)
		Starter.ProximaEjecucion = tiempo
        
		AddLog("Calendarización COMPLETADA para: " & DateTime.Time(tiempo))
        
	Catch
		AddLog("ERROR en CalendarizarProximaEjecucion: " & LastException.Message)
	End Try
End Sub


Sub TimerVerificacion_Tick
	If Starter.GlbGPSEnProceso Then
		' Actualizar estado del servicio en UI
		UpdateUI
		UpdateProximaUI
		
		' Verificar si el servicio sigue activo
		If Starter.ProximaEjecucion > 0 Then
			Dim ticksRestantes As Long = Starter.ProximaEjecucion - DateTime.Now
			If ticksRestantes < -30000 Then ' 30 segundos de tolerancia
				AddLog("ADVERTENCIA: Servicio posiblemente detenido")
				' Reintentar calendarización
				ProgramarProximaEjecucion
			End If
		End If
	End If
End Sub

Sub UpdateUI
	If Starter.GlbGPSEnProceso Then
		lblEstado.Text = "ACTIVO"
		lblEstado.TextColor = xui.Color_Green
		btnIniciar.Enabled = False
		btnDetener.Enabled = True
	Else
		lblEstado.Text = "INACTIVO"
		lblEstado.TextColor = xui.Color_Red
		btnIniciar.Enabled = True
		btnDetener.Enabled = False
		lblProxima.Text = "--:--"
	End If
End Sub

Sub UpdateProximaUI
	If Starter.GlbGPSEnProceso Then
		Dim ticksRestantes As Long = lcNextStart - DateTime.Now
		If ticksRestantes > 0 Then
			Dim minutos As Int = ticksRestantes / DateTime.TicksPerMinute
			Dim segundos As Int = (ticksRestantes Mod DateTime.TicksPerMinute) / DateTime.TicksPerSecond
			lblProxima.Text = minutos & "min " & segundos & "seg"
		Else
			lblProxima.Text = "EJECUTANDO..."
		End If
	End If
End Sub


' se llama desde el GPSService para actualizar logs
Public Sub ActualizarLogDesdeServicio(mensaje As String)
	AddLog("SERVICIO: " & mensaje)
End Sub

' se actualiza la próxima ejecución en la UI
Public Sub ActualizarProximaEjecucionUI(tiempo As Long)
	lblProxima.Text = DateTime.Time(tiempo)
	Starter.ProximaEjecucion = tiempo
End Sub


Sub CheckPermissions As Boolean
	Dim rp As RuntimePermissions
	Return rp.Check(rp.PERMISSION_ACCESS_FINE_LOCATION)
End Sub

Sub B4XPage_Resume
	UpdateUI
End Sub

