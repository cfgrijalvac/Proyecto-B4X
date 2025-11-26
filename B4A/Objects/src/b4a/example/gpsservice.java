package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.debug.*;

public class gpsservice extends android.app.Service{
	public static class gpsservice_BR extends android.content.BroadcastReceiver {

		@Override
		public void onReceive(android.content.Context context, android.content.Intent intent) {
            BA.LogInfo("** Receiver (gpsservice) OnReceive **");
			android.content.Intent in = new android.content.Intent(context, gpsservice.class);
			if (intent != null)
				in.putExtra("b4a_internal_intent", intent);
            ServiceHelper.StarterHelper.startServiceFromReceiver (context, in, false, BA.class);
		}

	}
    static gpsservice mostCurrent;
	public static BA processBA;
    private ServiceHelper _service;
    public static Class<?> getObject() {
		return gpsservice.class;
	}
	@Override
	public void onCreate() {
        super.onCreate();
        mostCurrent = this;
        if (processBA == null) {
		    processBA = new BA(this, null, null, "b4a.example", "b4a.example.gpsservice");
            if (BA.isShellModeRuntimeCheck(processBA)) {
                processBA.raiseEvent2(null, true, "SHELL", false);
		    }
            try {
                Class.forName(BA.applicationContext.getPackageName() + ".main").getMethod("initializeProcessGlobals").invoke(null, null);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            processBA.loadHtSubs(this.getClass());
            ServiceHelper.init();
        }
        _service = new ServiceHelper(this);
        processBA.service = this;
        
        if (BA.isShellModeRuntimeCheck(processBA)) {
			processBA.raiseEvent2(null, true, "CREATE", true, "b4a.example.gpsservice", processBA, _service, anywheresoftware.b4a.keywords.Common.Density);
		}
        if (!false && ServiceHelper.StarterHelper.startFromServiceCreate(processBA, false) == false) {
				
		}
		else {
            processBA.setActivityPaused(false);
            BA.LogInfo("*** Service (gpsservice) Create ***");
            processBA.raiseEvent(null, "service_create");
        }
        processBA.runHook("oncreate", this, null);
        if (false) {
			if (ServiceHelper.StarterHelper.runWaitForLayouts() == false) {
                BA.LogInfo("stopping spontaneous created service");
                stopSelf();
            }
		}
    }
		@Override
	public void onStart(android.content.Intent intent, int startId) {
		onStartCommand(intent, 0, 0);
    }
    @Override
    public int onStartCommand(final android.content.Intent intent, int flags, int startId) {
    	if (ServiceHelper.StarterHelper.onStartCommand(processBA, new Runnable() {
            public void run() {
                handleStart(intent);
            }}))
			;
		else {
			ServiceHelper.StarterHelper.addWaitForLayout (new Runnable() {
				public void run() {
                    processBA.setActivityPaused(false);
                    BA.LogInfo("** Service (gpsservice) Create **");
                    processBA.raiseEvent(null, "service_create");
					handleStart(intent);
                    ServiceHelper.StarterHelper.removeWaitForLayout();
				}
			});
		}
        processBA.runHook("onstartcommand", this, new Object[] {intent, flags, startId});
		return android.app.Service.START_STICKY;
    }
    public void onTaskRemoved(android.content.Intent rootIntent) {
        super.onTaskRemoved(rootIntent);
        if (false)
            processBA.raiseEvent(null, "service_taskremoved");
            
    }
    private void handleStart(android.content.Intent intent) {
    	BA.LogInfo("** Service (gpsservice) Start **");
    	java.lang.reflect.Method startEvent = processBA.htSubs.get("service_start");
    	if (startEvent != null) {
    		if (startEvent.getParameterTypes().length > 0) {
    			anywheresoftware.b4a.objects.IntentWrapper iw = ServiceHelper.StarterHelper.handleStartIntent(intent, _service, processBA);
    			processBA.raiseEvent(null, "service_start", iw);
    		}
    		else {
    			processBA.raiseEvent(null, "service_start");
    		}
    	}
    }

	public void onTimeout(int startId) {
        BA.LogInfo("** Service (gpsservice) Timeout **");
        anywheresoftware.b4a.objects.collections.Map params = new anywheresoftware.b4a.objects.collections.Map();
        params.Initialize();
        params.Put("StartId", startId);
        processBA.raiseEvent(null, "service_timeout", params);
            
    }
	@Override
	public void onDestroy() {
        super.onDestroy();
        if (false) {
            BA.LogInfo("** Service (gpsservice) Destroy (ignored)**");
        }
        else {
            BA.LogInfo("** Service (gpsservice) Destroy **");
		    processBA.raiseEvent(null, "service_destroy");
            processBA.service = null;
		    mostCurrent = null;
		    processBA.setActivityPaused(true);
            processBA.runHook("ondestroy", this, null);
        }
	}

@Override
	public android.os.IBinder onBind(android.content.Intent intent) {
		return null;
	}public anywheresoftware.b4a.keywords.Common __c = null;
public static anywheresoftware.b4a.phone.Phone.PhoneWakeState _pws = null;
public static anywheresoftware.b4a.objects.NotificationWrapper _gpsnotificacion = null;
public static uk.co.martinpearman.b4a.fusedlocationprovider.FusedLocationProviderWrapper _fusedlocationprovider1 = null;
public static uk.co.martinpearman.b4a.fusedlocationprovider.LocationRequest _locationrequest1 = null;
public b4a.example.dateutils _dateutils = null;
public b4a.example.main _main = null;
public b4a.example.starter _starter = null;
public b4a.example.rutinas _rutinas = null;
public b4a.example.b4xcollections _b4xcollections = null;
public b4a.example.b4xpages _b4xpages = null;
public b4a.example.keeprunningservice _keeprunningservice = null;
public b4a.example.httputils2service _httputils2service = null;
public b4a.example.xuiviewsutils _xuiviewsutils = null;
public static int  _calcular_distancia_desdeservicio(double _platitud,double _plongitud) throws Exception{
int _lcdistancia = 0;
anywheresoftware.b4a.gps.LocationWrapper _lclocation1 = null;
anywheresoftware.b4a.gps.LocationWrapper _lclocation2 = null;
 //BA.debugLineNum = 101;BA.debugLine="Sub Calcular_Distancia_DesdeServicio (PLatitud As";
 //BA.debugLineNum = 102;BA.debugLine="Dim lcDistancia As Int";
_lcdistancia = 0;
 //BA.debugLineNum = 103;BA.debugLine="Dim lcLocation1, lcLocation2 As Location";
_lclocation1 = new anywheresoftware.b4a.gps.LocationWrapper();
_lclocation2 = new anywheresoftware.b4a.gps.LocationWrapper();
 //BA.debugLineNum = 104;BA.debugLine="lcLocation1.Initialize";
_lclocation1.Initialize();
 //BA.debugLineNum = 105;BA.debugLine="lcLocation2.Initialize";
_lclocation2.Initialize();
 //BA.debugLineNum = 106;BA.debugLine="lcDistancia = 0";
_lcdistancia = (int) (0);
 //BA.debugLineNum = 108;BA.debugLine="If Starter.W_Latitud = 0 Or Starter.W_Longitud =";
if (mostCurrent._starter._w_latitud /*double*/ ==0 || mostCurrent._starter._w_longitud /*double*/ ==0) { 
 //BA.debugLineNum = 109;BA.debugLine="lcDistancia = 0";
_lcdistancia = (int) (0);
 }else {
 //BA.debugLineNum = 111;BA.debugLine="lcLocation1.Latitude = PLatitud";
_lclocation1.setLatitude(_platitud);
 //BA.debugLineNum = 112;BA.debugLine="lcLocation1.Longitude = PLongitud";
_lclocation1.setLongitude(_plongitud);
 //BA.debugLineNum = 113;BA.debugLine="lcLocation2.Latitude = Starter.W_Latitud";
_lclocation2.setLatitude(mostCurrent._starter._w_latitud /*double*/ );
 //BA.debugLineNum = 114;BA.debugLine="lcLocation2.Longitude = Starter.W_Longitud";
_lclocation2.setLongitude(mostCurrent._starter._w_longitud /*double*/ );
 //BA.debugLineNum = 115;BA.debugLine="lcDistancia = lcLocation1.DistanceTo(lcLocation2";
_lcdistancia = (int) (_lclocation1.DistanceTo((android.location.Location)(_lclocation2.getObject())));
 };
 //BA.debugLineNum = 117;BA.debugLine="Return lcDistancia";
if (true) return _lcdistancia;
 //BA.debugLineNum = 118;BA.debugLine="End Sub";
return 0;
}
public static String  _createnotification() throws Exception{
 //BA.debugLineNum = 44;BA.debugLine="Sub CreateNotification";
 //BA.debugLineNum = 46;BA.debugLine="GPSNotificacion.Initialize";
_gpsnotificacion.Initialize();
 //BA.debugLineNum = 47;BA.debugLine="GPSNotificacion.Icon = \"icon\"";
_gpsnotificacion.setIcon("icon");
 //BA.debugLineNum = 50;BA.debugLine="GPSNotificacion.SetInfo(\"GPS Service\", \"Monitoreo";
_gpsnotificacion.SetInfoNew(processBA,BA.ObjectToCharSequence("GPS Service"),BA.ObjectToCharSequence("Monitoreo activo"),(Object)(""));
 //BA.debugLineNum = 51;BA.debugLine="End Sub";
return "";
}
public static String  _ejecutartomagpsdesdeservicio() throws Exception{
 //BA.debugLineNum = 53;BA.debugLine="Sub EjecutarTomaGPSDesdeServicio";
 //BA.debugLineNum = 54;BA.debugLine="Log(\"GPSService - Conectando FusedLocationProvide";
anywheresoftware.b4a.keywords.Common.LogImpl("72883585","GPSService - Conectando FusedLocationProvider...",0);
 //BA.debugLineNum = 55;BA.debugLine="Try";
try { //BA.debugLineNum = 56;BA.debugLine="FusedLocationProvider1.Connect";
_fusedlocationprovider1.Connect();
 } 
       catch (Exception e5) {
			processBA.setLastException(e5); //BA.debugLineNum = 58;BA.debugLine="Log(\"GPSService - Error conectando: \" & LastExce";
anywheresoftware.b4a.keywords.Common.LogImpl("72883589","GPSService - Error conectando: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 //BA.debugLineNum = 59;BA.debugLine="ProgramarReintento";
_programarreintento();
 };
 //BA.debugLineNum = 61;BA.debugLine="End Sub";
return "";
}
public static String  _fusedlocationprovider1_connectionsuccess() throws Exception{
 //BA.debugLineNum = 63;BA.debugLine="Sub FusedLocationProvider1_ConnectionSuccess";
 //BA.debugLineNum = 64;BA.debugLine="Log(\"GPSService - FusedLocationProvider conectado";
anywheresoftware.b4a.keywords.Common.LogImpl("72949121","GPSService - FusedLocationProvider conectado",0);
 //BA.debugLineNum = 65;BA.debugLine="FusedLocationProvider1.RequestLocationUpdates(Loc";
_fusedlocationprovider1.RequestLocationUpdates((com.google.android.gms.location.LocationRequest)(_locationrequest1.getObject()));
 //BA.debugLineNum = 66;BA.debugLine="End Sub";
return "";
}
public static String  _fusedlocationprovider1_locationchanged(anywheresoftware.b4a.gps.LocationWrapper _location1) throws Exception{
String _mensaje = "";
 //BA.debugLineNum = 68;BA.debugLine="Sub FusedLocationProvider1_LocationChanged(Locatio";
 //BA.debugLineNum = 69;BA.debugLine="If Starter.GlbGPSEnProceso Then";
if (mostCurrent._starter._glbgpsenproceso /*boolean*/ ) { 
 //BA.debugLineNum = 70;BA.debugLine="Dim mensaje As String = \"Ubicación: \" & NumberFo";
_mensaje = "Ubicación: "+anywheresoftware.b4a.keywords.Common.NumberFormat2(_location1.getLatitude(),(int) (1),(int) (6),(int) (6),anywheresoftware.b4a.keywords.Common.False)+", "+anywheresoftware.b4a.keywords.Common.NumberFormat2(_location1.getLongitude(),(int) (1),(int) (6),(int) (6),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 71;BA.debugLine="Log(\"GPSService - \" & mensaje)";
anywheresoftware.b4a.keywords.Common.LogImpl("73014659","GPSService - "+_mensaje,0);
 //BA.debugLineNum = 73;BA.debugLine="NotificarMainPage(mensaje)";
_notificarmainpage(_mensaje);
 //BA.debugLineNum = 74;BA.debugLine="ProcesarUbicacionDesdeServicio(Location1)";
_procesarubicaciondesdeservicio(_location1);
 //BA.debugLineNum = 77;BA.debugLine="FusedLocationProvider1.Disconnect";
_fusedlocationprovider1.Disconnect();
 //BA.debugLineNum = 78;BA.debugLine="ProgramarProximaEjecucionDesdeServicio";
_programarproximaejecuciondesdeservicio();
 };
 //BA.debugLineNum = 80;BA.debugLine="End Sub";
return "";
}
public static String  _notificarmainpage(String _mensaje) throws Exception{
Object _page = null;
b4a.example.b4xmainpage _mainpage = null;
 //BA.debugLineNum = 160;BA.debugLine="Sub NotificarMainPage(mensaje As String)";
 //BA.debugLineNum = 161;BA.debugLine="Try";
try { //BA.debugLineNum = 162;BA.debugLine="If B4XPages.MainPage.IsInitialized Then";
if (mostCurrent._b4xpages._mainpage /*b4a.example.b4xmainpage*/ (processBA).IsInitialized /*boolean*/ ()) { 
 //BA.debugLineNum = 163;BA.debugLine="Dim page As Object = B4XPages.GetPage(\"MainPage";
_page = mostCurrent._b4xpages._getpage /*Object*/ (processBA,"MainPage");
 //BA.debugLineNum = 164;BA.debugLine="If page Is B4XMainPage Then";
if (_page instanceof b4a.example.b4xmainpage) { 
 //BA.debugLineNum = 165;BA.debugLine="Dim mainPage As B4XMainPage = page";
_mainpage = (b4a.example.b4xmainpage)(_page);
 //BA.debugLineNum = 166;BA.debugLine="CallSubDelayed2(mainPage, \"ActualizarLogDesdeS";
anywheresoftware.b4a.keywords.Common.CallSubDelayed2(processBA,(Object)(_mainpage),"ActualizarLogDesdeServicio",(Object)(_mensaje));
 };
 };
 } 
       catch (Exception e10) {
			processBA.setLastException(e10); //BA.debugLineNum = 171;BA.debugLine="Log(\"No se pudo notificar a MainPage: \" & mensaj";
anywheresoftware.b4a.keywords.Common.LogImpl("73342347","No se pudo notificar a MainPage: "+_mensaje,0);
 };
 //BA.debugLineNum = 173;BA.debugLine="End Sub";
return "";
}
public static String  _procesarubicaciondesdeservicio(anywheresoftware.b4a.gps.LocationWrapper _location1) throws Exception{
 //BA.debugLineNum = 82;BA.debugLine="Sub ProcesarUbicacionDesdeServicio(Location1 As Lo";
 //BA.debugLineNum = 83;BA.debugLine="Try";
try { //BA.debugLineNum = 84;BA.debugLine="Starter.GlbGPSLatitud = Location1.Latitude";
mostCurrent._starter._glbgpslatitud /*double*/  = _location1.getLatitude();
 //BA.debugLineNum = 85;BA.debugLine="Starter.GlbGPSLongitud = Location1.Longitude";
mostCurrent._starter._glbgpslongitud /*double*/  = _location1.getLongitude();
 //BA.debugLineNum = 86;BA.debugLine="Starter.GLBGPSAltitud = Location1.Altitude";
mostCurrent._starter._glbgpsaltitud /*double*/  = _location1.getAltitude();
 //BA.debugLineNum = 87;BA.debugLine="Starter.GlbGPSDistancia = Calcular_Distancia_Des";
mostCurrent._starter._glbgpsdistancia /*int*/  = _calcular_distancia_desdeservicio(_location1.getLatitude(),_location1.getLongitude());
 //BA.debugLineNum = 88;BA.debugLine="Starter.GlbGPSFecha = Rutinas.Get_Format_Date(Da";
mostCurrent._starter._glbgpsfecha /*String*/  = mostCurrent._rutinas._get_format_date /*String*/ (processBA,anywheresoftware.b4a.keywords.Common.DateTime.getNow(),mostCurrent._starter._sysformatofecha /*String*/ );
 //BA.debugLineNum = 90;BA.debugLine="Rutinas.Write_GPS(Location1.Latitude, Location1.";
mostCurrent._rutinas._write_gps /*String*/ (processBA,_location1.getLatitude(),_location1.getLongitude(),mostCurrent._starter._glbgpsdistancia /*int*/ ,_location1.getBearing(),_location1.getSpeed(),_location1.getAltitude(),_location1.getAccuracy(),"A");
 //BA.debugLineNum = 94;BA.debugLine="Log(\"GPSService - Ubicación guardada\")";
anywheresoftware.b4a.keywords.Common.LogImpl("73080204","GPSService - Ubicación guardada",0);
 } 
       catch (Exception e10) {
			processBA.setLastException(e10); //BA.debugLineNum = 97;BA.debugLine="Log(\"GPSService - Error procesando ubicación: \"";
anywheresoftware.b4a.keywords.Common.LogImpl("73080207","GPSService - Error procesando ubicación: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 99;BA.debugLine="End Sub";
return "";
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 6;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 7;BA.debugLine="Dim PWS As PhoneWakeState";
_pws = new anywheresoftware.b4a.phone.Phone.PhoneWakeState();
 //BA.debugLineNum = 8;BA.debugLine="Dim GPSNotificacion As Notification";
_gpsnotificacion = new anywheresoftware.b4a.objects.NotificationWrapper();
 //BA.debugLineNum = 9;BA.debugLine="Dim FusedLocationProvider1 As FusedLocationProvid";
_fusedlocationprovider1 = new uk.co.martinpearman.b4a.fusedlocationprovider.FusedLocationProviderWrapper();
 //BA.debugLineNum = 10;BA.debugLine="Private LocationRequest1 As LocationRequest";
_locationrequest1 = new uk.co.martinpearman.b4a.fusedlocationprovider.LocationRequest();
 //BA.debugLineNum = 11;BA.debugLine="End Sub";
return "";
}
public static String  _programarproximaejecuciondesdeservicio() throws Exception{
long _lcnextstart = 0L;
 //BA.debugLineNum = 120;BA.debugLine="Sub ProgramarProximaEjecucionDesdeServicio";
 //BA.debugLineNum = 121;BA.debugLine="If Starter.SysGPSRuta = \"S\" Then";
if ((mostCurrent._starter._sysgpsruta /*String*/ ).equals("S")) { 
 //BA.debugLineNum = 122;BA.debugLine="Dim lcNextStart As Long";
_lcnextstart = 0L;
 //BA.debugLineNum = 124;BA.debugLine="If DateTime.GetHour(DateTime.Now) < Starter.SysG";
if (anywheresoftware.b4a.keywords.Common.DateTime.GetHour(anywheresoftware.b4a.keywords.Common.DateTime.getNow())<mostCurrent._starter._sysgpshorafinal /*int*/ ) { 
 //BA.debugLineNum = 125;BA.debugLine="Try";
try { //BA.debugLineNum = 126;BA.debugLine="lcNextStart = DateTime.Now + (Starter.SysGPSRu";
_lcnextstart = (long) (anywheresoftware.b4a.keywords.Common.DateTime.getNow()+(mostCurrent._starter._sysgpsrutatiempo /*int*/ *anywheresoftware.b4a.keywords.Common.DateTime.TicksPerMinute));
 //BA.debugLineNum = 127;BA.debugLine="StartServiceAt(\"GPSService\", lcNextStart, Fals";
anywheresoftware.b4a.keywords.Common.StartServiceAt(processBA,(Object)("GPSService"),_lcnextstart,anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 128;BA.debugLine="Starter.FlagGPSCalendarizado = True";
mostCurrent._starter._flaggpscalendarizado /*boolean*/  = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 129;BA.debugLine="Log(\"GPSService - Próxima ejecución: \" & DateT";
anywheresoftware.b4a.keywords.Common.LogImpl("73211273","GPSService - Próxima ejecución: "+anywheresoftware.b4a.keywords.Common.DateTime.Time(_lcnextstart),0);
 //BA.debugLineNum = 130;BA.debugLine="NotificarMainPage(\"Próxima: \" & DateTime.Time(";
_notificarmainpage("Próxima: "+anywheresoftware.b4a.keywords.Common.DateTime.Time(_lcnextstart));
 } 
       catch (Exception e11) {
			processBA.setLastException(e11); //BA.debugLineNum = 132;BA.debugLine="Log(\"GPSService - Error en calendarización: \"";
anywheresoftware.b4a.keywords.Common.LogImpl("73211276","GPSService - Error en calendarización: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 //BA.debugLineNum = 133;BA.debugLine="Starter.FlagGPSCalendarizado = False";
mostCurrent._starter._flaggpscalendarizado /*boolean*/  = anywheresoftware.b4a.keywords.Common.False;
 };
 }else {
 //BA.debugLineNum = 136;BA.debugLine="Try";
try { //BA.debugLineNum = 137;BA.debugLine="lcNextStart = DateTime.Now";
_lcnextstart = anywheresoftware.b4a.keywords.Common.DateTime.getNow();
 //BA.debugLineNum = 138;BA.debugLine="lcNextStart = lcNextStart - (DateTime.GetHour(";
_lcnextstart = (long) (_lcnextstart-(anywheresoftware.b4a.keywords.Common.DateTime.GetHour(_lcnextstart)*anywheresoftware.b4a.keywords.Common.DateTime.TicksPerHour)-(anywheresoftware.b4a.keywords.Common.DateTime.GetMinute(_lcnextstart)*anywheresoftware.b4a.keywords.Common.DateTime.TicksPerMinute)-(anywheresoftware.b4a.keywords.Common.DateTime.GetSecond(_lcnextstart)*anywheresoftware.b4a.keywords.Common.DateTime.TicksPerSecond));
 //BA.debugLineNum = 141;BA.debugLine="lcNextStart = lcNextStart + DateTime.TicksPerD";
_lcnextstart = (long) (_lcnextstart+anywheresoftware.b4a.keywords.Common.DateTime.TicksPerDay+(mostCurrent._starter._sysgpshorainicio /*int*/ *anywheresoftware.b4a.keywords.Common.DateTime.TicksPerHour));
 //BA.debugLineNum = 143;BA.debugLine="StartServiceAt(\"GPSService\", lcNextStart, Fals";
anywheresoftware.b4a.keywords.Common.StartServiceAt(processBA,(Object)("GPSService"),_lcnextstart,anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 144;BA.debugLine="Starter.FlagGPSCalendarizado = True";
mostCurrent._starter._flaggpscalendarizado /*boolean*/  = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 145;BA.debugLine="Log(\"GPSService - Programado para mañana: \" &";
anywheresoftware.b4a.keywords.Common.LogImpl("73211289","GPSService - Programado para mañana: "+anywheresoftware.b4a.keywords.Common.DateTime.Time(_lcnextstart),0);
 } 
       catch (Exception e23) {
			processBA.setLastException(e23); //BA.debugLineNum = 147;BA.debugLine="Log(\"GPSService - Error programando para mañan";
anywheresoftware.b4a.keywords.Common.LogImpl("73211291","GPSService - Error programando para mañana: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 //BA.debugLineNum = 148;BA.debugLine="Starter.FlagGPSCalendarizado = False";
mostCurrent._starter._flaggpscalendarizado /*boolean*/  = anywheresoftware.b4a.keywords.Common.False;
 };
 };
 };
 //BA.debugLineNum = 152;BA.debugLine="End Sub";
return "";
}
public static String  _programarreintento() throws Exception{
long _reintentotime = 0L;
 //BA.debugLineNum = 154;BA.debugLine="Sub ProgramarReintento";
 //BA.debugLineNum = 155;BA.debugLine="Dim reintentoTime As Long = DateTime.Now + (2 * D";
_reintentotime = (long) (anywheresoftware.b4a.keywords.Common.DateTime.getNow()+(2*anywheresoftware.b4a.keywords.Common.DateTime.TicksPerMinute));
 //BA.debugLineNum = 156;BA.debugLine="StartServiceAt(\"GPSService\", reintentoTime, False";
anywheresoftware.b4a.keywords.Common.StartServiceAt(processBA,(Object)("GPSService"),_reintentotime,anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 157;BA.debugLine="NotificarMainPage(\"Reintentando en 2 minutos\")";
_notificarmainpage("Reintentando en 2 minutos");
 //BA.debugLineNum = 158;BA.debugLine="End Sub";
return "";
}
public static String  _service_create() throws Exception{
 //BA.debugLineNum = 13;BA.debugLine="Sub Service_Create";
 //BA.debugLineNum = 14;BA.debugLine="Service.AutomaticForegroundMode = Service.AUTOMAT";
mostCurrent._service.AutomaticForegroundMode = mostCurrent._service.AUTOMATIC_FOREGROUND_NEVER;
 //BA.debugLineNum = 15;BA.debugLine="Log(\"GPSService -> Service Create\")";
anywheresoftware.b4a.keywords.Common.LogImpl("72686978","GPSService -> Service Create",0);
 //BA.debugLineNum = 16;BA.debugLine="PWS.PartialLock";
_pws.PartialLock(processBA);
 //BA.debugLineNum = 18;BA.debugLine="FusedLocationProvider1.Initialize(\"FusedLocationP";
_fusedlocationprovider1.Initialize(processBA,"FusedLocationProvider1");
 //BA.debugLineNum = 20;BA.debugLine="LocationRequest1.Initialize";
_locationrequest1.Initialize();
 //BA.debugLineNum = 21;BA.debugLine="LocationRequest1.SetInterval(1000)";
_locationrequest1.SetInterval((long) (1000));
 //BA.debugLineNum = 22;BA.debugLine="LocationRequest1.SetPriority(LocationRequest1.Pri";
_locationrequest1.SetPriority(_locationrequest1.Priority.PRIORITY_HIGH_ACCURACY);
 //BA.debugLineNum = 23;BA.debugLine="LocationRequest1.SetSmallestDisplacement(1)";
_locationrequest1.SetSmallestDisplacement((float) (1));
 //BA.debugLineNum = 27;BA.debugLine="End Sub";
return "";
}
public static String  _service_destroy() throws Exception{
 //BA.debugLineNum = 175;BA.debugLine="Sub Service_Destroy";
 //BA.debugLineNum = 176;BA.debugLine="Starter.GlbGPSEnProceso = False";
mostCurrent._starter._glbgpsenproceso /*boolean*/  = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 177;BA.debugLine="PWS.ReleasePartialLock";
_pws.ReleasePartialLock();
 //BA.debugLineNum = 179;BA.debugLine="Try";
try { //BA.debugLineNum = 180;BA.debugLine="FusedLocationProvider1.Disconnect";
_fusedlocationprovider1.Disconnect();
 } 
       catch (Exception e6) {
			processBA.setLastException(e6); };
 //BA.debugLineNum = 184;BA.debugLine="Service.StopForeground(1)";
mostCurrent._service.StopForeground((int) (1));
 //BA.debugLineNum = 185;BA.debugLine="Log(\"GPSService - Service_Destroy\")";
anywheresoftware.b4a.keywords.Common.LogImpl("73407882","GPSService - Service_Destroy",0);
 //BA.debugLineNum = 186;BA.debugLine="End Sub";
return "";
}
public static String  _service_start(anywheresoftware.b4a.objects.IntentWrapper _startingintent) throws Exception{
 //BA.debugLineNum = 29;BA.debugLine="Sub Service_Start (StartingIntent As Intent)";
 //BA.debugLineNum = 30;BA.debugLine="Try";
try { //BA.debugLineNum = 31;BA.debugLine="CreateNotification";
_createnotification();
 //BA.debugLineNum = 32;BA.debugLine="Service.StartForeground(1, GPSNotificacion)";
mostCurrent._service.StartForeground((int) (1),(android.app.Notification)(_gpsnotificacion.getObject()));
 } 
       catch (Exception e5) {
			processBA.setLastException(e5); //BA.debugLineNum = 34;BA.debugLine="Log(\"Error en notificación foreground: \" & LastE";
anywheresoftware.b4a.keywords.Common.LogImpl("72752517","Error en notificación foreground: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 37;BA.debugLine="Starter.GlbGPSEnProceso = True";
mostCurrent._starter._glbgpsenproceso /*boolean*/  = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 38;BA.debugLine="NotificarMainPage(\"Servicio GPS iniciado\")";
_notificarmainpage("Servicio GPS iniciado");
 //BA.debugLineNum = 40;BA.debugLine="EjecutarTomaGPSDesdeServicio";
_ejecutartomagpsdesdeservicio();
 //BA.debugLineNum = 41;BA.debugLine="ProgramarProximaEjecucionDesdeServicio";
_programarproximaejecuciondesdeservicio();
 //BA.debugLineNum = 42;BA.debugLine="End Sub";
return "";
}
}
