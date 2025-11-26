package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class b4xmainpage extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.example.b4xmainpage");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.example.b4xmainpage.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _root = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lblestado = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _txthorainicio = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lblproxima = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _txthorafin = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _txtintervalo = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _btniniciar = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _btndetener = null;
public b4a.example3.customlistview _lvlogs = null;
public long _lcnextstart = 0L;
public anywheresoftware.b4a.objects.Timer _timerverificacion = null;
public b4a.example.dateutils _dateutils = null;
public b4a.example.main _main = null;
public b4a.example.starter _starter = null;
public b4a.example.gpsservice _gpsservice = null;
public b4a.example.rutinas _rutinas = null;
public b4a.example.b4xcollections _b4xcollections = null;
public b4a.example.b4xpages _b4xpages = null;
public b4a.example.keeprunningservice _keeprunningservice = null;
public b4a.example.httputils2service _httputils2service = null;
public b4a.example.xuiviewsutils _xuiviewsutils = null;
public String  _actualizarlogdesdeservicio(String _mensaje) throws Exception{
 //BA.debugLineNum = 265;BA.debugLine="Public Sub ActualizarLogDesdeServicio(mensaje As S";
 //BA.debugLineNum = 266;BA.debugLine="AddLog(\"SERVICIO: \" & mensaje)";
_addlog("SERVICIO: "+_mensaje);
 //BA.debugLineNum = 267;BA.debugLine="End Sub";
return "";
}
public String  _actualizarproximaejecucionui(long _tiempo) throws Exception{
 //BA.debugLineNum = 270;BA.debugLine="Public Sub ActualizarProximaEjecucionUI(tiempo As";
 //BA.debugLineNum = 271;BA.debugLine="lblProxima.Text = DateTime.Time(tiempo)";
_lblproxima.setText(BA.ObjectToCharSequence(__c.DateTime.Time(_tiempo)));
 //BA.debugLineNum = 272;BA.debugLine="Starter.ProximaEjecucion = tiempo";
_starter._proximaejecucion /*long*/  = _tiempo;
 //BA.debugLineNum = 273;BA.debugLine="End Sub";
return "";
}
public String  _addlog(String _mensaje) throws Exception{
String _timestamp = "";
String _textoparaui = "";
String _textoparaide = "";
 //BA.debugLineNum = 60;BA.debugLine="Sub AddLog(mensaje As String)";
 //BA.debugLineNum = 61;BA.debugLine="Dim timestamp As String = DateTime.Time(DateTime.";
_timestamp = __c.DateTime.Time(__c.DateTime.getNow());
 //BA.debugLineNum = 62;BA.debugLine="Dim textoParaUI As String = timestamp & \" - \" & m";
_textoparaui = _timestamp+" - "+_mensaje;
 //BA.debugLineNum = 63;BA.debugLine="Dim textoParaIDE As String = \"GPS_SYSTEM: \" &";
_textoparaide = "GPS_SYSTEM: "+_timestamp+" - "+_mensaje;
 //BA.debugLineNum = 66;BA.debugLine="lvLogs.AddTextItem(textoParaUI, \"\")";
_lvlogs._addtextitem((Object)(_textoparaui),(Object)(""));
 //BA.debugLineNum = 69;BA.debugLine="Log(textoParaIDE)";
__c.LogImpl("7851977",_textoparaide,0);
 //BA.debugLineNum = 77;BA.debugLine="lvLogs.JumpToItem(lvLogs.Size - 1)";
_lvlogs._jumptoitem((int) (_lvlogs._getsize()-1));
 //BA.debugLineNum = 78;BA.debugLine="End Sub";
return "";
}
public String  _b4xpage_created(anywheresoftware.b4a.objects.B4XViewWrapper _root1) throws Exception{
 //BA.debugLineNum = 31;BA.debugLine="Private Sub B4XPage_Created (Root1 As B4XView)";
 //BA.debugLineNum = 32;BA.debugLine="Root = Root1";
_root = _root1;
 //BA.debugLineNum = 33;BA.debugLine="Root.LoadLayout(\"MainPage\")";
_root.LoadLayout("MainPage",ba);
 //BA.debugLineNum = 35;BA.debugLine="InitializeComponents";
_initializecomponents();
 //BA.debugLineNum = 36;BA.debugLine="End Sub";
return "";
}
public String  _b4xpage_resume() throws Exception{
 //BA.debugLineNum = 281;BA.debugLine="Sub B4XPage_Resume";
 //BA.debugLineNum = 282;BA.debugLine="UpdateUI";
_updateui();
 //BA.debugLineNum = 283;BA.debugLine="End Sub";
return "";
}
public String  _btndetener_click() throws Exception{
 //BA.debugLineNum = 82;BA.debugLine="Private Sub btnDetener_Click";
 //BA.debugLineNum = 83;BA.debugLine="DetenerServicioGPS";
_detenerserviciogps();
 //BA.debugLineNum = 84;BA.debugLine="End Sub";
return "";
}
public String  _btniniciar_click() throws Exception{
 //BA.debugLineNum = 86;BA.debugLine="Private Sub btnIniciar_Click";
 //BA.debugLineNum = 87;BA.debugLine="If CheckPermissions Then";
if (_checkpermissions()) { 
 //BA.debugLineNum = 88;BA.debugLine="IniciarServicioGPS";
_iniciarserviciogps();
 }else {
 //BA.debugLineNum = 90;BA.debugLine="xui.MsgboxAsync(\"Se necesitan permisos de ubicac";
_xui.MsgboxAsync(ba,BA.ObjectToCharSequence("Se necesitan permisos de ubicación"),BA.ObjectToCharSequence("Permisos"));
 };
 //BA.debugLineNum = 92;BA.debugLine="End Sub";
return "";
}
public String  _calendarizarproximaejecucion(long _tiempo) throws Exception{
 //BA.debugLineNum = 190;BA.debugLine="Sub CalendarizarProximaEjecucion(tiempo As Long)";
 //BA.debugLineNum = 191;BA.debugLine="Try";
try { //BA.debugLineNum = 192;BA.debugLine="Log(\"Intentando calendarizar para: \" & DateTime.";
__c.LogImpl("71310722","Intentando calendarizar para: "+__c.DateTime.Time(_tiempo),0);
 //BA.debugLineNum = 195;BA.debugLine="If tiempo <= DateTime.Now Then";
if (_tiempo<=__c.DateTime.getNow()) { 
 //BA.debugLineNum = 196;BA.debugLine="AddLog(\"AVISO: Tiempo en pasado, ajustando...\")";
_addlog("AVISO: Tiempo en pasado, ajustando...");
 //BA.debugLineNum = 197;BA.debugLine="tiempo = DateTime.Now + 60000 ' 1 minuto en el";
_tiempo = (long) (__c.DateTime.getNow()+60000);
 };
 //BA.debugLineNum = 200;BA.debugLine="AddLog(\"Iniciando StartServiceAt...\")";
_addlog("Iniciando StartServiceAt...");
 //BA.debugLineNum = 203;BA.debugLine="StartServiceAt(\"gpsservice\", tiempo, False)";
__c.StartServiceAt(ba,(Object)("gpsservice"),_tiempo,__c.False);
 //BA.debugLineNum = 206;BA.debugLine="lblProxima.Text = DateTime.Time(tiempo)";
_lblproxima.setText(BA.ObjectToCharSequence(__c.DateTime.Time(_tiempo)));
 //BA.debugLineNum = 207;BA.debugLine="Starter.ProximaEjecucion = tiempo";
_starter._proximaejecucion /*long*/  = _tiempo;
 //BA.debugLineNum = 209;BA.debugLine="AddLog(\"Calendarización COMPLETADA para: \" & Dat";
_addlog("Calendarización COMPLETADA para: "+__c.DateTime.Time(_tiempo));
 } 
       catch (Exception e13) {
			ba.setLastException(e13); //BA.debugLineNum = 212;BA.debugLine="AddLog(\"ERROR en CalendarizarProximaEjecucion: \"";
_addlog("ERROR en CalendarizarProximaEjecucion: "+__c.LastException(ba).getMessage());
 };
 //BA.debugLineNum = 214;BA.debugLine="End Sub";
return "";
}
public String  _cancelaralarmaspendientes() throws Exception{
 //BA.debugLineNum = 132;BA.debugLine="Sub CancelarAlarmasPendientes";
 //BA.debugLineNum = 133;BA.debugLine="Try";
try { //BA.debugLineNum = 135;BA.debugLine="StopService(GPSService)";
__c.StopService(ba,(Object)(_gpsservice.getObject()));
 //BA.debugLineNum = 136;BA.debugLine="AddLog(\"Servicio detenido - Alarmas canceladas\")";
_addlog("Servicio detenido - Alarmas canceladas");
 } 
       catch (Exception e5) {
			ba.setLastException(e5); //BA.debugLineNum = 138;BA.debugLine="AddLog(\"Error: \" & LastException)";
_addlog("Error: "+BA.ObjectToString(__c.LastException(ba)));
 };
 //BA.debugLineNum = 140;BA.debugLine="End Sub";
return "";
}
public boolean  _checkpermissions() throws Exception{
anywheresoftware.b4a.objects.RuntimePermissions _rp = null;
 //BA.debugLineNum = 276;BA.debugLine="Sub CheckPermissions As Boolean";
 //BA.debugLineNum = 277;BA.debugLine="Dim rp As RuntimePermissions";
_rp = new anywheresoftware.b4a.objects.RuntimePermissions();
 //BA.debugLineNum = 278;BA.debugLine="Return rp.Check(rp.PERMISSION_ACCESS_FINE_LOCATIO";
if (true) return _rp.Check(_rp.PERMISSION_ACCESS_FINE_LOCATION);
 //BA.debugLineNum = 279;BA.debugLine="End Sub";
return false;
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 10;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 11;BA.debugLine="Private Root As B4XView";
_root = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 12;BA.debugLine="Private xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 14;BA.debugLine="Private lblEstado As B4XView";
_lblestado = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 15;BA.debugLine="Private txtHoraInicio As B4XView";
_txthorainicio = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 16;BA.debugLine="Private lblProxima As B4XView";
_lblproxima = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 17;BA.debugLine="Private txtHoraFin As B4XView";
_txthorafin = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 18;BA.debugLine="Private txtIntervalo As B4XView";
_txtintervalo = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 19;BA.debugLine="Private btnIniciar As B4XView";
_btniniciar = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 20;BA.debugLine="Private btnDetener As B4XView";
_btndetener = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 21;BA.debugLine="Private lvLogs As CustomListView";
_lvlogs = new b4a.example3.customlistview();
 //BA.debugLineNum = 22;BA.debugLine="Private lcNextStart As Long";
_lcnextstart = 0L;
 //BA.debugLineNum = 23;BA.debugLine="Private TimerVerificacion As Timer";
_timerverificacion = new anywheresoftware.b4a.objects.Timer();
 //BA.debugLineNum = 24;BA.debugLine="End Sub";
return "";
}
public String  _detenerserviciogps() throws Exception{
 //BA.debugLineNum = 120;BA.debugLine="Sub DetenerServicioGPS";
 //BA.debugLineNum = 121;BA.debugLine="Starter.GlbGPSEnProceso = False";
_starter._glbgpsenproceso /*boolean*/  = __c.False;
 //BA.debugLineNum = 122;BA.debugLine="Starter.SysGPSRuta = \"N\" ' Desactivar calendariza";
_starter._sysgpsruta /*String*/  = "N";
 //BA.debugLineNum = 123;BA.debugLine="TimerVerificacion.Enabled = False";
_timerverificacion.setEnabled(__c.False);
 //BA.debugLineNum = 126;BA.debugLine="CancelarAlarmasPendientes";
_cancelaralarmaspendientes();
 //BA.debugLineNum = 128;BA.debugLine="UpdateUI";
_updateui();
 //BA.debugLineNum = 129;BA.debugLine="Log(\"Servicio GPS DETENIDO - Alarmas canceladas\")";
__c.LogImpl("71114121","Servicio GPS DETENIDO - Alarmas canceladas",0);
 //BA.debugLineNum = 130;BA.debugLine="End Sub";
return "";
}
public String  _iniciarserviciogps() throws Exception{
 //BA.debugLineNum = 94;BA.debugLine="Sub IniciarServicioGPS";
 //BA.debugLineNum = 95;BA.debugLine="If CheckPermissions Then";
if (_checkpermissions()) { 
 //BA.debugLineNum = 96;BA.debugLine="Log(\"=== INICIANDO SISTEMA GPS ===\")";
__c.LogImpl("71048578","=== INICIANDO SISTEMA GPS ===",0);
 //BA.debugLineNum = 97;BA.debugLine="Log(\"Permisos de ubicación: OK\")";
__c.LogImpl("71048579","Permisos de ubicación: OK",0);
 //BA.debugLineNum = 100;BA.debugLine="Starter.SysGPSHoraInicio = txtHoraInicio.Text";
_starter._sysgpshorainicio /*int*/  = (int)(Double.parseDouble(_txthorainicio.getText()));
 //BA.debugLineNum = 101;BA.debugLine="Starter.SysGPSHoraFinal = txtHoraFin.Text";
_starter._sysgpshorafinal /*int*/  = (int)(Double.parseDouble(_txthorafin.getText()));
 //BA.debugLineNum = 102;BA.debugLine="Starter.SysGPSRutaTiempo = txtIntervalo.Text";
_starter._sysgpsrutatiempo /*int*/  = (int)(Double.parseDouble(_txtintervalo.getText()));
 //BA.debugLineNum = 103;BA.debugLine="Starter.SysGPSRuta = \"S\"";
_starter._sysgpsruta /*String*/  = "S";
 //BA.debugLineNum = 104;BA.debugLine="Starter.GlbGPSEnProceso = True";
_starter._glbgpsenproceso /*boolean*/  = __c.True;
 //BA.debugLineNum = 105;BA.debugLine="TimerVerificacion.Enabled = True";
_timerverificacion.setEnabled(__c.True);
 //BA.debugLineNum = 107;BA.debugLine="Log(\"Configuración guardada - Hora: \" & txtHoraI";
__c.LogImpl("71048589","Configuración guardada - Hora: "+_txthorainicio.getText()+"-"+_txthorafin.getText()+", Intervalo: "+_txtintervalo.getText()+"min",0);
 //BA.debugLineNum = 110;BA.debugLine="ProgramarProximaEjecucion";
_programarproximaejecucion();
 //BA.debugLineNum = 112;BA.debugLine="UpdateUI";
_updateui();
 //BA.debugLineNum = 113;BA.debugLine="Log(\"SISTEMA GPS INICIADO CORRECTAMENTE\")";
__c.LogImpl("71048595","SISTEMA GPS INICIADO CORRECTAMENTE",0);
 }else {
 //BA.debugLineNum = 115;BA.debugLine="Log(\"ERROR: Permisos de ubicación denegados\")";
__c.LogImpl("71048597","ERROR: Permisos de ubicación denegados",0);
 //BA.debugLineNum = 116;BA.debugLine="xui.MsgboxAsync(\"Se necesitan permisos de ubicac";
_xui.MsgboxAsync(ba,BA.ObjectToCharSequence("Se necesitan permisos de ubicación"),BA.ObjectToCharSequence("Permisos"));
 };
 //BA.debugLineNum = 118;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 26;BA.debugLine="Public Sub Initialize";
 //BA.debugLineNum = 28;BA.debugLine="End Sub";
return "";
}
public String  _initializecomponents() throws Exception{
 //BA.debugLineNum = 38;BA.debugLine="Sub InitializeComponents";
 //BA.debugLineNum = 42;BA.debugLine="TimerVerificacion.Initialize(\"TimerVerificacion\",";
_timerverificacion.Initialize(ba,"TimerVerificacion",(long) (30000));
 //BA.debugLineNum = 45;BA.debugLine="lvLogs.AsView.Height = 160dip";
_lvlogs._asview().setHeight(__c.DipToCurrent((int) (160)));
 //BA.debugLineNum = 46;BA.debugLine="lvLogs.AsView.Width = 90%x";
_lvlogs._asview().setWidth(__c.PerXToCurrent((float) (90),ba));
 //BA.debugLineNum = 49;BA.debugLine="txtHoraInicio.Text = 8";
_txthorainicio.setText(BA.ObjectToCharSequence(8));
 //BA.debugLineNum = 50;BA.debugLine="txtHoraFin.Text = 18";
_txthorafin.setText(BA.ObjectToCharSequence(18));
 //BA.debugLineNum = 51;BA.debugLine="txtIntervalo.Text = 5";
_txtintervalo.setText(BA.ObjectToCharSequence(5));
 //BA.debugLineNum = 54;BA.debugLine="lcNextStart = 0";
_lcnextstart = (long) (0);
 //BA.debugLineNum = 55;BA.debugLine="Starter.ProximaEjecucion = 0";
_starter._proximaejecucion /*long*/  = (long) (0);
 //BA.debugLineNum = 57;BA.debugLine="Log(\"Sistema inicializado y limpiado\")";
__c.LogImpl("7786451","Sistema inicializado y limpiado",0);
 //BA.debugLineNum = 58;BA.debugLine="End Sub";
return "";
}
public String  _programarproximaejecucion() throws Exception{
 //BA.debugLineNum = 143;BA.debugLine="Sub ProgramarProximaEjecucion";
 //BA.debugLineNum = 144;BA.debugLine="If Starter.SysGPSRuta = \"S\" Then";
if ((_starter._sysgpsruta /*String*/ ).equals("S")) { 
 //BA.debugLineNum = 145;BA.debugLine="Log(\"Programando próxima ejecución...\")";
__c.LogImpl("71245186","Programando próxima ejecución...",0);
 //BA.debugLineNum = 147;BA.debugLine="If DateTime.GetHour(DateTime.Now) < Starter.SysG";
if (__c.DateTime.GetHour(__c.DateTime.getNow())<_starter._sysgpshorafinal /*int*/ ) { 
 //BA.debugLineNum = 148;BA.debugLine="Try";
try { //BA.debugLineNum = 149;BA.debugLine="AddLog(\"Dentro de horario laboral\")";
_addlog("Dentro de horario laboral");
 //BA.debugLineNum = 150;BA.debugLine="lcNextStart = DateTime.Now + (Starter.SysGPSRu";
_lcnextstart = (long) (__c.DateTime.getNow()+(_starter._sysgpsrutatiempo /*int*/ *__c.DateTime.TicksPerMinute));
 //BA.debugLineNum = 153;BA.debugLine="CalendarizarProximaEjecucion(lcNextStart)";
_calendarizarproximaejecucion(_lcnextstart);
 //BA.debugLineNum = 154;BA.debugLine="Starter.FlagGPSCalendarizado = True";
_starter._flaggpscalendarizado /*boolean*/  = __c.True;
 //BA.debugLineNum = 156;BA.debugLine="AddLog(\"Próxima ejecución: \" & DateTime.Date(l";
_addlog("Próxima ejecución: "+__c.DateTime.Date(_lcnextstart)+" "+__c.DateTime.Time(_lcnextstart));
 //BA.debugLineNum = 157;BA.debugLine="AddLog(\"Calendarización exitosa\")";
_addlog("Calendarización exitosa");
 } 
       catch (Exception e12) {
			ba.setLastException(e12); //BA.debugLineNum = 160;BA.debugLine="AddLog(\"ERROR en calendarización horario norma";
_addlog("ERROR en calendarización horario normal: "+BA.ObjectToString(__c.LastException(ba)));
 //BA.debugLineNum = 161;BA.debugLine="AddLog(\"Mensaje: \" & LastException.Message)";
_addlog("Mensaje: "+__c.LastException(ba).getMessage());
 //BA.debugLineNum = 162;BA.debugLine="Starter.FlagGPSCalendarizado = False";
_starter._flaggpscalendarizado /*boolean*/  = __c.False;
 };
 }else {
 //BA.debugLineNum = 165;BA.debugLine="AddLog(\"Fuera de horario laboral - Programando";
_addlog("Fuera de horario laboral - Programando para mañana");
 //BA.debugLineNum = 167;BA.debugLine="Try";
try { //BA.debugLineNum = 168;BA.debugLine="lcNextStart = DateTime.Now";
_lcnextstart = __c.DateTime.getNow();
 //BA.debugLineNum = 169;BA.debugLine="lcNextStart = lcNextStart - (DateTime.GetHour(";
_lcnextstart = (long) (_lcnextstart-(__c.DateTime.GetHour(_lcnextstart)*__c.DateTime.TicksPerHour)-(__c.DateTime.GetMinute(_lcnextstart)*__c.DateTime.TicksPerMinute)-(__c.DateTime.GetSecond(_lcnextstart)*__c.DateTime.TicksPerSecond));
 //BA.debugLineNum = 173;BA.debugLine="lcNextStart = lcNextStart + DateTime.TicksPerD";
_lcnextstart = (long) (_lcnextstart+__c.DateTime.TicksPerDay);
 //BA.debugLineNum = 174;BA.debugLine="lcNextStart = lcNextStart + (Starter.SysGPSHor";
_lcnextstart = (long) (_lcnextstart+(_starter._sysgpshorainicio /*int*/ *__c.DateTime.TicksPerHour));
 //BA.debugLineNum = 177;BA.debugLine="CalendarizarProximaEjecucion(lcNextStart)";
_calendarizarproximaejecucion(_lcnextstart);
 //BA.debugLineNum = 178;BA.debugLine="Starter.FlagGPSCalendarizado = True";
_starter._flaggpscalendarizado /*boolean*/  = __c.True;
 //BA.debugLineNum = 179;BA.debugLine="AddLog(\"Calendarización para mañana exitosa: \"";
_addlog("Calendarización para mañana exitosa: "+__c.DateTime.Time(_lcnextstart));
 } 
       catch (Exception e27) {
			ba.setLastException(e27); //BA.debugLineNum = 182;BA.debugLine="AddLog(\"ERROR en calendarización mañana: \" & L";
_addlog("ERROR en calendarización mañana: "+BA.ObjectToString(__c.LastException(ba)));
 //BA.debugLineNum = 183;BA.debugLine="AddLog(\"Mensaje: \" & LastException.Message)";
_addlog("Mensaje: "+__c.LastException(ba).getMessage());
 //BA.debugLineNum = 184;BA.debugLine="Starter.FlagGPSCalendarizado = False";
_starter._flaggpscalendarizado /*boolean*/  = __c.False;
 };
 };
 };
 //BA.debugLineNum = 188;BA.debugLine="End Sub";
return "";
}
public String  _timerverificacion_tick() throws Exception{
long _ticksrestantes = 0L;
 //BA.debugLineNum = 217;BA.debugLine="Sub TimerVerificacion_Tick";
 //BA.debugLineNum = 218;BA.debugLine="If Starter.GlbGPSEnProceso Then";
if (_starter._glbgpsenproceso /*boolean*/ ) { 
 //BA.debugLineNum = 220;BA.debugLine="UpdateUI";
_updateui();
 //BA.debugLineNum = 221;BA.debugLine="UpdateProximaUI";
_updateproximaui();
 //BA.debugLineNum = 224;BA.debugLine="If Starter.ProximaEjecucion > 0 Then";
if (_starter._proximaejecucion /*long*/ >0) { 
 //BA.debugLineNum = 225;BA.debugLine="Dim ticksRestantes As Long = Starter.ProximaEje";
_ticksrestantes = (long) (_starter._proximaejecucion /*long*/ -__c.DateTime.getNow());
 //BA.debugLineNum = 226;BA.debugLine="If ticksRestantes < -30000 Then ' 30 segundos d";
if (_ticksrestantes<-30000) { 
 //BA.debugLineNum = 227;BA.debugLine="AddLog(\"ADVERTENCIA: Servicio posiblemente det";
_addlog("ADVERTENCIA: Servicio posiblemente detenido");
 //BA.debugLineNum = 229;BA.debugLine="ProgramarProximaEjecucion";
_programarproximaejecucion();
 };
 };
 };
 //BA.debugLineNum = 233;BA.debugLine="End Sub";
return "";
}
public String  _updateproximaui() throws Exception{
long _ticksrestantes = 0L;
int _minutos = 0;
int _segundos = 0;
 //BA.debugLineNum = 250;BA.debugLine="Sub UpdateProximaUI";
 //BA.debugLineNum = 251;BA.debugLine="If Starter.GlbGPSEnProceso Then";
if (_starter._glbgpsenproceso /*boolean*/ ) { 
 //BA.debugLineNum = 252;BA.debugLine="Dim ticksRestantes As Long = lcNextStart - DateT";
_ticksrestantes = (long) (_lcnextstart-__c.DateTime.getNow());
 //BA.debugLineNum = 253;BA.debugLine="If ticksRestantes > 0 Then";
if (_ticksrestantes>0) { 
 //BA.debugLineNum = 254;BA.debugLine="Dim minutos As Int = ticksRestantes / DateTime.";
_minutos = (int) (_ticksrestantes/(double)__c.DateTime.TicksPerMinute);
 //BA.debugLineNum = 255;BA.debugLine="Dim segundos As Int = (ticksRestantes Mod DateT";
_segundos = (int) ((_ticksrestantes%__c.DateTime.TicksPerMinute)/(double)__c.DateTime.TicksPerSecond);
 //BA.debugLineNum = 256;BA.debugLine="lblProxima.Text = minutos & \"min \" & segundos &";
_lblproxima.setText(BA.ObjectToCharSequence(BA.NumberToString(_minutos)+"min "+BA.NumberToString(_segundos)+"seg"));
 }else {
 //BA.debugLineNum = 258;BA.debugLine="lblProxima.Text = \"EJECUTANDO...\"";
_lblproxima.setText(BA.ObjectToCharSequence("EJECUTANDO..."));
 };
 };
 //BA.debugLineNum = 261;BA.debugLine="End Sub";
return "";
}
public String  _updateui() throws Exception{
 //BA.debugLineNum = 235;BA.debugLine="Sub UpdateUI";
 //BA.debugLineNum = 236;BA.debugLine="If Starter.GlbGPSEnProceso Then";
if (_starter._glbgpsenproceso /*boolean*/ ) { 
 //BA.debugLineNum = 237;BA.debugLine="lblEstado.Text = \"ACTIVO\"";
_lblestado.setText(BA.ObjectToCharSequence("ACTIVO"));
 //BA.debugLineNum = 238;BA.debugLine="lblEstado.TextColor = xui.Color_Green";
_lblestado.setTextColor(_xui.Color_Green);
 //BA.debugLineNum = 239;BA.debugLine="btnIniciar.Enabled = False";
_btniniciar.setEnabled(__c.False);
 //BA.debugLineNum = 240;BA.debugLine="btnDetener.Enabled = True";
_btndetener.setEnabled(__c.True);
 }else {
 //BA.debugLineNum = 242;BA.debugLine="lblEstado.Text = \"INACTIVO\"";
_lblestado.setText(BA.ObjectToCharSequence("INACTIVO"));
 //BA.debugLineNum = 243;BA.debugLine="lblEstado.TextColor = xui.Color_Red";
_lblestado.setTextColor(_xui.Color_Red);
 //BA.debugLineNum = 244;BA.debugLine="btnIniciar.Enabled = True";
_btniniciar.setEnabled(__c.True);
 //BA.debugLineNum = 245;BA.debugLine="btnDetener.Enabled = False";
_btndetener.setEnabled(__c.False);
 //BA.debugLineNum = 246;BA.debugLine="lblProxima.Text = \"--:--\"";
_lblproxima.setText(BA.ObjectToCharSequence("--:--"));
 };
 //BA.debugLineNum = 248;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
if (BA.fastSubCompare(sub, "ACTUALIZARLOGDESDESERVICIO"))
	return _actualizarlogdesdeservicio((String) args[0]);
if (BA.fastSubCompare(sub, "B4XPAGE_CREATED"))
	return _b4xpage_created((anywheresoftware.b4a.objects.B4XViewWrapper) args[0]);
return BA.SubDelegator.SubNotFound;
}
}
