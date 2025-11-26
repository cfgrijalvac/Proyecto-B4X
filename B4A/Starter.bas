B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Service
Version=9.85
@EndOfDesignText@
#Region  Service Attributes 
	#StartAtBoot: False
	#ExcludeFromLibrary: True
#End Region

Sub Process_Globals
	'These global variables will be declared once when the application starts.
	'These variables can be accessed from all modules.
	Public SysGPSHoraInicio As Int = 8
	Public SysGPSHoraFinal As Int = 16
	Public SysGPSRutaTiempo As Int = 10
	Public SysGPSRuta As String = "S"
	Public GlbGPSEnProceso As Boolean = False
	Public GlbGPSEstado As String = "I"
	Public FlagGPSCalendarizado As Boolean = False
	Public SysDebugMode As Boolean = True
	Public SysAutoEnvio As Boolean = True
	Public ProximaEjecucion As Long = 0
	
	'nuevas variables adaptar GPS
	Public GlbGPSLatitud As Double
	Public GlbGPSLongitud As Double
	Public GLBGPSAltitud As Double
	Public GlbGPSDistancia As Int
	Public GlbGPSFecha As String
	Public SysGPSNotificacion As String = "N" ' N=Normal, I=Insistente
	Public SysFormatoFecha As String = "yyyy-MM-dd HH:mm:ss"
	Public W_Latitud As Double = 0 ' Latitud de referencia para cálculos
	Public W_Longitud As Double = 0 ' Longitud de referencia para cálculos
	Public SysGPSPrecision As String = "HIGH" ' HIGH, MEDIUM, LOW
End Sub

Sub Service_Create
	'This is the program entry point.
	'This is a good place to load resources that are not specific to a single activity.

End Sub

Sub Service_Start (StartingIntent As Intent)
	Service.StopAutomaticForeground 'Starter service can start in the foreground state in some edge cases.
	
End Sub

Sub Service_TaskRemoved
	'This event will be raised when the user removes the app from the recent apps list.
End Sub

'Return true to allow the OS default exceptions handler to handle the uncaught exception.
Sub Application_Error (Error As Exception, StackTrace As String) As Boolean
	Return True
End Sub

Sub Service_Destroy

End Sub
