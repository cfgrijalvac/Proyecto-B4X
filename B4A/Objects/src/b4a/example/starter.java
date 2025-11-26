package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.debug.*;

public class starter extends android.app.Service{
	public static class starter_BR extends android.content.BroadcastReceiver {

		@Override
		public void onReceive(android.content.Context context, android.content.Intent intent) {
            BA.LogInfo("** Receiver (starter) OnReceive **");
			android.content.Intent in = new android.content.Intent(context, starter.class);
			if (intent != null)
				in.putExtra("b4a_internal_intent", intent);
            ServiceHelper.StarterHelper.startServiceFromReceiver (context, in, true, BA.class);
		}

	}
    static starter mostCurrent;
	public static BA processBA;
    private ServiceHelper _service;
    public static Class<?> getObject() {
		return starter.class;
	}
	@Override
	public void onCreate() {
        super.onCreate();
        mostCurrent = this;
        if (processBA == null) {
		    processBA = new BA(this, null, null, "b4a.example", "b4a.example.starter");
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
			processBA.raiseEvent2(null, true, "CREATE", true, "b4a.example.starter", processBA, _service, anywheresoftware.b4a.keywords.Common.Density);
		}
        if (!true && ServiceHelper.StarterHelper.startFromServiceCreate(processBA, false) == false) {
				
		}
		else {
            processBA.setActivityPaused(false);
            BA.LogInfo("*** Service (starter) Create ***");
            processBA.raiseEvent(null, "service_create");
        }
        processBA.runHook("oncreate", this, null);
        if (true) {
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
                    BA.LogInfo("** Service (starter) Create **");
                    processBA.raiseEvent(null, "service_create");
					handleStart(intent);
                    ServiceHelper.StarterHelper.removeWaitForLayout();
				}
			});
		}
        processBA.runHook("onstartcommand", this, new Object[] {intent, flags, startId});
		return android.app.Service.START_NOT_STICKY;
    }
    public void onTaskRemoved(android.content.Intent rootIntent) {
        super.onTaskRemoved(rootIntent);
        if (true)
            processBA.raiseEvent(null, "service_taskremoved");
            
    }
    private void handleStart(android.content.Intent intent) {
    	BA.LogInfo("** Service (starter) Start **");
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
        BA.LogInfo("** Service (starter) Timeout **");
        anywheresoftware.b4a.objects.collections.Map params = new anywheresoftware.b4a.objects.collections.Map();
        params.Initialize();
        params.Put("StartId", startId);
        processBA.raiseEvent(null, "service_timeout", params);
            
    }
	@Override
	public void onDestroy() {
        super.onDestroy();
        if (true) {
            BA.LogInfo("** Service (starter) Destroy (ignored)**");
        }
        else {
            BA.LogInfo("** Service (starter) Destroy **");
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
public static int _sysgpshorainicio = 0;
public static int _sysgpshorafinal = 0;
public static int _sysgpsrutatiempo = 0;
public static String _sysgpsruta = "";
public static boolean _glbgpsenproceso = false;
public static String _glbgpsestado = "";
public static boolean _flaggpscalendarizado = false;
public static boolean _sysdebugmode = false;
public static boolean _sysautoenvio = false;
public static long _proximaejecucion = 0L;
public static double _glbgpslatitud = 0;
public static double _glbgpslongitud = 0;
public static double _glbgpsaltitud = 0;
public static int _glbgpsdistancia = 0;
public static String _glbgpsfecha = "";
public static String _sysgpsnotificacion = "";
public static String _sysformatofecha = "";
public static double _w_latitud = 0;
public static double _w_longitud = 0;
public static String _sysgpsprecision = "";
public b4a.example.dateutils _dateutils = null;
public b4a.example.main _main = null;
public b4a.example.gpsservice _gpsservice = null;
public b4a.example.rutinas _rutinas = null;
public b4a.example.b4xcollections _b4xcollections = null;
public b4a.example.b4xpages _b4xpages = null;
public b4a.example.keeprunningservice _keeprunningservice = null;
public b4a.example.httputils2service _httputils2service = null;
public b4a.example.xuiviewsutils _xuiviewsutils = null;
public static boolean  _application_error(anywheresoftware.b4a.objects.B4AException _error,String _stacktrace) throws Exception{
 //BA.debugLineNum = 49;BA.debugLine="Sub Application_Error (Error As Exception, StackTr";
 //BA.debugLineNum = 50;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 51;BA.debugLine="End Sub";
return false;
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 6;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 9;BA.debugLine="Public SysGPSHoraInicio As Int = 8";
_sysgpshorainicio = (int) (8);
 //BA.debugLineNum = 10;BA.debugLine="Public SysGPSHoraFinal As Int = 16";
_sysgpshorafinal = (int) (16);
 //BA.debugLineNum = 11;BA.debugLine="Public SysGPSRutaTiempo As Int = 10";
_sysgpsrutatiempo = (int) (10);
 //BA.debugLineNum = 12;BA.debugLine="Public SysGPSRuta As String = \"S\"";
_sysgpsruta = "S";
 //BA.debugLineNum = 13;BA.debugLine="Public GlbGPSEnProceso As Boolean = False";
_glbgpsenproceso = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 14;BA.debugLine="Public GlbGPSEstado As String = \"I\"";
_glbgpsestado = "I";
 //BA.debugLineNum = 15;BA.debugLine="Public FlagGPSCalendarizado As Boolean = False";
_flaggpscalendarizado = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 16;BA.debugLine="Public SysDebugMode As Boolean = True";
_sysdebugmode = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 17;BA.debugLine="Public SysAutoEnvio As Boolean = True";
_sysautoenvio = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 18;BA.debugLine="Public ProximaEjecucion As Long = 0";
_proximaejecucion = (long) (0);
 //BA.debugLineNum = 21;BA.debugLine="Public GlbGPSLatitud As Double";
_glbgpslatitud = 0;
 //BA.debugLineNum = 22;BA.debugLine="Public GlbGPSLongitud As Double";
_glbgpslongitud = 0;
 //BA.debugLineNum = 23;BA.debugLine="Public GLBGPSAltitud As Double";
_glbgpsaltitud = 0;
 //BA.debugLineNum = 24;BA.debugLine="Public GlbGPSDistancia As Int";
_glbgpsdistancia = 0;
 //BA.debugLineNum = 25;BA.debugLine="Public GlbGPSFecha As String";
_glbgpsfecha = "";
 //BA.debugLineNum = 26;BA.debugLine="Public SysGPSNotificacion As String = \"N\" ' N=Nor";
_sysgpsnotificacion = "N";
 //BA.debugLineNum = 27;BA.debugLine="Public SysFormatoFecha As String = \"yyyy-MM-dd HH";
_sysformatofecha = "yyyy-MM-dd HH:mm:ss";
 //BA.debugLineNum = 28;BA.debugLine="Public W_Latitud As Double = 0 ' Latitud de refer";
_w_latitud = 0;
 //BA.debugLineNum = 29;BA.debugLine="Public W_Longitud As Double = 0 ' Longitud de ref";
_w_longitud = 0;
 //BA.debugLineNum = 30;BA.debugLine="Public SysGPSPrecision As String = \"HIGH\" ' HIGH,";
_sysgpsprecision = "HIGH";
 //BA.debugLineNum = 31;BA.debugLine="End Sub";
return "";
}
public static String  _service_create() throws Exception{
 //BA.debugLineNum = 33;BA.debugLine="Sub Service_Create";
 //BA.debugLineNum = 37;BA.debugLine="End Sub";
return "";
}
public static String  _service_destroy() throws Exception{
 //BA.debugLineNum = 53;BA.debugLine="Sub Service_Destroy";
 //BA.debugLineNum = 55;BA.debugLine="End Sub";
return "";
}
public static String  _service_start(anywheresoftware.b4a.objects.IntentWrapper _startingintent) throws Exception{
 //BA.debugLineNum = 39;BA.debugLine="Sub Service_Start (StartingIntent As Intent)";
 //BA.debugLineNum = 40;BA.debugLine="Service.StopAutomaticForeground 'Starter service";
mostCurrent._service.StopAutomaticForeground();
 //BA.debugLineNum = 42;BA.debugLine="End Sub";
return "";
}
public static String  _service_taskremoved() throws Exception{
 //BA.debugLineNum = 44;BA.debugLine="Sub Service_TaskRemoved";
 //BA.debugLineNum = 46;BA.debugLine="End Sub";
return "";
}
}
