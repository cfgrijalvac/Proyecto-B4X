B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=StaticCode
Version=13.4
@EndOfDesignText@
'Code module
'Subs in this code module will be accessible from all modules.
Sub Process_Globals
	'These global variables will be declared once when the application starts.
	'These variables can be accessed from all modules.

End Sub

'Formatear fecha según el formato especificado
Public Sub Get_Format_Date (Fecha As Long, Formato As String) As String
	Dim FechaFormateada As String
	DateTime.DateFormat = Formato
	FechaFormateada = DateTime.Date(Fecha)
	Return FechaFormateada
End Sub

'Escribir log si está en modo debug
Public Sub Write_Log(Tipo As String, Mensaje As String)
	If Starter.SysDebugMode Then
		Log("LOG_" & Tipo & ": " & Mensaje)
	End If
End Sub

'Escribir datos GPS en la base de datos
Public Sub Write_GPS(Latitud As Double, Longitud As Double, Distancia As Int, _
					Bearing As Float, Speed As Float, Altitud As Double, _
					Accuracy As Float, Estado As String)
	
	' Prueba para log
	Log("GPS Guardado: " & Latitud & ", " & Longitud & " - Dist: " & Distancia & "m")
	
End Sub

'Verificar si hay datos para enviar al servidor
Public Sub Datos_a_Enviar_Servidor As Int
	' Por ahora retornamos 1 para simular que hay datos
	Return 1
End Sub