package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class rutinas {
private static rutinas mostCurrent = new rutinas();
public static Object getObject() {
    throw new RuntimeException("Code module does not support this method.");
}
 public anywheresoftware.b4a.keywords.Common __c = null;
public b4a.example.dateutils _dateutils = null;
public b4a.example.main _main = null;
public b4a.example.starter _starter = null;
public b4a.example.gpsservice _gpsservice = null;
public b4a.example.b4xcollections _b4xcollections = null;
public b4a.example.b4xpages _b4xpages = null;
public b4a.example.keeprunningservice _keeprunningservice = null;
public b4a.example.httputils2service _httputils2service = null;
public b4a.example.xuiviewsutils _xuiviewsutils = null;
public static int  _datos_a_enviar_servidor(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 35;BA.debugLine="Public Sub Datos_a_Enviar_Servidor As Int";
 //BA.debugLineNum = 37;BA.debugLine="Return 1";
if (true) return (int) (1);
 //BA.debugLineNum = 38;BA.debugLine="End Sub";
return 0;
}
public static String  _get_format_date(anywheresoftware.b4a.BA _ba,long _fecha,String _formato) throws Exception{
String _fechaformateada = "";
 //BA.debugLineNum = 10;BA.debugLine="Public Sub Get_Format_Date (Fecha As Long, Formato";
 //BA.debugLineNum = 11;BA.debugLine="Dim FechaFormateada As String";
_fechaformateada = "";
 //BA.debugLineNum = 12;BA.debugLine="DateTime.DateFormat = Formato";
anywheresoftware.b4a.keywords.Common.DateTime.setDateFormat(_formato);
 //BA.debugLineNum = 13;BA.debugLine="FechaFormateada = DateTime.Date(Fecha)";
_fechaformateada = anywheresoftware.b4a.keywords.Common.DateTime.Date(_fecha);
 //BA.debugLineNum = 14;BA.debugLine="Return FechaFormateada";
if (true) return _fechaformateada;
 //BA.debugLineNum = 15;BA.debugLine="End Sub";
return "";
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 3;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 7;BA.debugLine="End Sub";
return "";
}
public static String  _write_gps(anywheresoftware.b4a.BA _ba,double _latitud,double _longitud,int _distancia,float _bearing,float _speed,double _altitud,float _accuracy,String _estado) throws Exception{
 //BA.debugLineNum = 25;BA.debugLine="Public Sub Write_GPS(Latitud As Double, Longitud A";
 //BA.debugLineNum = 30;BA.debugLine="Log(\"GPS Guardado: \" & Latitud & \", \" & Longitud";
anywheresoftware.b4a.keywords.Common.LogImpl("73670021","GPS Guardado: "+BA.NumberToString(_latitud)+", "+BA.NumberToString(_longitud)+" - Dist: "+BA.NumberToString(_distancia)+"m",0);
 //BA.debugLineNum = 32;BA.debugLine="End Sub";
return "";
}
public static String  _write_log(anywheresoftware.b4a.BA _ba,String _tipo,String _mensaje) throws Exception{
 //BA.debugLineNum = 18;BA.debugLine="Public Sub Write_Log(Tipo As String, Mensaje As St";
 //BA.debugLineNum = 19;BA.debugLine="If Starter.SysDebugMode Then";
if (mostCurrent._starter._sysdebugmode /*boolean*/ ) { 
 //BA.debugLineNum = 20;BA.debugLine="Log(\"LOG_\" & Tipo & \": \" & Mensaje)";
anywheresoftware.b4a.keywords.Common.LogImpl("73604482","LOG_"+_tipo+": "+_mensaje,0);
 };
 //BA.debugLineNum = 22;BA.debugLine="End Sub";
return "";
}
}
