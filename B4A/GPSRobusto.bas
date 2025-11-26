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
	'These global variables will be declared once when the application starts.
	'These variables can be accessed from all modules.
	Dim PWS As PhoneWakeState
	Dim GPSNotificacion As Notification
	Dim FusedLocationProvider1 As FusedLocationProvider

End Sub

Sub Service_Create
	Service.AutomaticForegroundMode = Service.AUTOMATIC_FOREGROUND_NEVER
	Log("GPSRobusto -> Service Create")
	PWS.PartialLock
	FusedLocationProvider1.Initialize("FusedLocationProvider1")
	Update_GPS_Notification(True)

End Sub

Sub Service_Start (StartingIntent As Intent)
	Service.StopAutomaticForeground 'Call this when the background task completes (if there is one)
	Service.StartForeground(1, GPSNotificacion)
	
	If Starter.SysDebugMode Then
		Rutinas.Write_Log("GPSRobusto Start", "Iniciando servicio robusto")
	End If
	
	Starter.GlbGPSEnProceso = True
	
	' Lógica de calendarización (similar a tu código actual)
	ProgramarProximaEjecucionRobusta
	
	' Conectar FusedLocationProvider
	Try
		FusedLocationProvider1.Connect
		Log("GPSRobusto - Conectado a FusedLocationProvider")
	Catch
		Log("Error conectando FusedLocationProvider: " & LastException.Message)
	End Try
End Sub

Sub Service_Destroy

End Sub
