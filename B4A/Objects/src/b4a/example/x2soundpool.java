package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class x2soundpool extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.example.x2soundpool");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.example.x2soundpool.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.collections.Map _sounds = null;
public anywheresoftware.b4a.objects.MediaPlayerWrapper _mp = null;
public anywheresoftware.b4a.audio.SoundPoolWrapper _pool = null;
public boolean _mutesounds = false;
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
public String  _addsound(String _name,String _dir,String _filename) throws Exception{
 //BA.debugLineNum = 52;BA.debugLine="Public Sub AddSound (Name As String, Dir As String";
 //BA.debugLineNum = 53;BA.debugLine="Name = Name.ToLowerCase";
_name = _name.toLowerCase();
 //BA.debugLineNum = 60;BA.debugLine="sounds.Put(Name, pool.Load(Dir, FileName))";
_sounds.Put((Object)(_name),(Object)(_pool.Load(_dir,_filename)));
 //BA.debugLineNum = 62;BA.debugLine="End Sub";
return "";
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 2;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 3;BA.debugLine="Private sounds As Map";
_sounds = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 4;BA.debugLine="Private mp As MediaPlayer";
_mp = new anywheresoftware.b4a.objects.MediaPlayerWrapper();
 //BA.debugLineNum = 10;BA.debugLine="Private pool As SoundPool";
_pool = new anywheresoftware.b4a.audio.SoundPoolWrapper();
 //BA.debugLineNum = 12;BA.debugLine="Public MuteSounds As Boolean";
_mutesounds = false;
 //BA.debugLineNum = 13;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba) throws Exception{
innerInitialize(_ba);
anywheresoftware.b4j.object.JavaObject _jo = null;
 //BA.debugLineNum = 15;BA.debugLine="Public Sub Initialize";
 //BA.debugLineNum = 16;BA.debugLine="sounds.Initialize";
_sounds.Initialize();
 //BA.debugLineNum = 20;BA.debugLine="pool.Initialize(4)";
_pool.Initialize((int) (4));
 //BA.debugLineNum = 21;BA.debugLine="mp.Initialize";
_mp.Initialize();
 //BA.debugLineNum = 23;BA.debugLine="Dim jo As JavaObject";
_jo = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 24;BA.debugLine="jo.InitializeContext";
_jo.InitializeContext(ba);
 //BA.debugLineNum = 25;BA.debugLine="jo.RunMethod(\"setVolumeControlStream\", Array(3))";
_jo.RunMethod("setVolumeControlStream",new Object[]{(Object)(3)});
 //BA.debugLineNum = 28;BA.debugLine="End Sub";
return "";
}
public String  _playmusic(String _dir,String _filename) throws Exception{
 //BA.debugLineNum = 30;BA.debugLine="Public Sub PlayMusic (Dir As String, FileName As S";
 //BA.debugLineNum = 31;BA.debugLine="If mp.IsInitialized Then mp.Stop";
if (_mp.IsInitialized()) { 
_mp.Stop();};
 //BA.debugLineNum = 37;BA.debugLine="mp.Load(Dir, FileName)";
_mp.Load(_dir,_filename);
 //BA.debugLineNum = 38;BA.debugLine="mp.Looping = True";
_mp.setLooping(__c.True);
 //BA.debugLineNum = 39;BA.debugLine="mp.Play";
_mp.Play();
 //BA.debugLineNum = 45;BA.debugLine="End Sub";
return "";
}
public String  _playsound(String _name) throws Exception{
 //BA.debugLineNum = 65;BA.debugLine="Public Sub PlaySound (Name As String)";
 //BA.debugLineNum = 66;BA.debugLine="PlaySound2(Name, 1)";
_playsound2(_name,(float) (1));
 //BA.debugLineNum = 67;BA.debugLine="End Sub";
return "";
}
public String  _playsound2(String _name,float _volume) throws Exception{
 //BA.debugLineNum = 71;BA.debugLine="Public Sub PlaySound2 (Name As String, Volume As F";
 //BA.debugLineNum = 72;BA.debugLine="If MuteSounds Then Return";
if (_mutesounds) { 
if (true) return "";};
 //BA.debugLineNum = 73;BA.debugLine="Name = Name.ToLowerCase";
_name = _name.toLowerCase();
 //BA.debugLineNum = 80;BA.debugLine="pool.Play(sounds.Get(Name), Volume, Volume, 1, 0,";
_pool.Play((int)(BA.ObjectToNumber(_sounds.Get((Object)(_name)))),_volume,_volume,(int) (1),(int) (0),(float) (1));
 //BA.debugLineNum = 82;BA.debugLine="End Sub";
return "";
}
public String  _stopmusic() throws Exception{
 //BA.debugLineNum = 47;BA.debugLine="Public Sub StopMusic";
 //BA.debugLineNum = 48;BA.debugLine="If mp.IsInitialized Then mp.Stop";
if (_mp.IsInitialized()) { 
_mp.Stop();};
 //BA.debugLineNum = 49;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
