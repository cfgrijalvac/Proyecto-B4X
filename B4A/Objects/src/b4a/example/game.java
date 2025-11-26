package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class game extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.example.game");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.example.game.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public b4a.example.x2utils _x2 = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public anywheresoftware.b4a.objects.B2World _world = null;
public b4a.example.x2bodywrapper _ground = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ivforeground = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ivbackground = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _lblstats = null;
public b4a.example.x2tilemap _tilemap = null;
public String _objectlayer = "";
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
public boolean  _beforetimestep(b4a.example.x2utils._x2gamestep _gs) throws Exception{
 //BA.debugLineNum = 41;BA.debugLine="Public Sub BeforeTimeStep (GS As X2GameStep) As Bo";
 //BA.debugLineNum = 42;BA.debugLine="Return False";
if (true) return __c.False;
 //BA.debugLineNum = 43;BA.debugLine="End Sub";
return false;
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 5;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 6;BA.debugLine="Public X2 As X2Utils";
_x2 = new b4a.example.x2utils();
 //BA.debugLineNum = 7;BA.debugLine="Private xui As XUI 'ignore";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 8;BA.debugLine="Public world As B2World";
_world = new anywheresoftware.b4a.objects.B2World();
 //BA.debugLineNum = 9;BA.debugLine="Public Ground As X2BodyWrapper";
_ground = new b4a.example.x2bodywrapper();
 //BA.debugLineNum = 10;BA.debugLine="Private ivForeground As B4XView";
_ivforeground = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 11;BA.debugLine="Private ivBackground As B4XView";
_ivbackground = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 12;BA.debugLine="Public lblStats As B4XView";
_lblstats = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 13;BA.debugLine="Public TileMap As X2TileMap";
_tilemap = new b4a.example.x2tilemap();
 //BA.debugLineNum = 14;BA.debugLine="Public Const ObjectLayer As String = \"Object Laye";
_objectlayer = "Object Layer 1";
 //BA.debugLineNum = 15;BA.debugLine="End Sub";
return "";
}
public String  _drawingcomplete() throws Exception{
 //BA.debugLineNum = 36;BA.debugLine="Public Sub DrawingComplete";
 //BA.debugLineNum = 38;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.B4XViewWrapper _parent) throws Exception{
innerInitialize(_ba);
float _worldwidth = 0f;
float _worldheight = 0f;
 //BA.debugLineNum = 17;BA.debugLine="Public Sub Initialize (Parent As B4XView)";
 //BA.debugLineNum = 18;BA.debugLine="Parent.LoadLayout(\"GameLayout\")";
_parent.LoadLayout("GameLayout",ba);
 //BA.debugLineNum = 19;BA.debugLine="world.Initialize(\"world\", world.CreateVec2(0, -10";
_world.Initialize(ba,"world",_world.CreateVec2((float) (0),(float) (-10)));
 //BA.debugLineNum = 20;BA.debugLine="X2.Initialize(Me, ivForeground, world)";
_x2._initialize /*String*/ (ba,(b4a.example.game)(this),_ivforeground,_world);
 //BA.debugLineNum = 21;BA.debugLine="Dim WorldWidth As Float = 6 'meters";
_worldwidth = (float) (6);
 //BA.debugLineNum = 22;BA.debugLine="Dim WorldHeight As Float = WorldWidth / 1.333 'sa";
_worldheight = (float) (_worldwidth/(double)1.333);
 //BA.debugLineNum = 23;BA.debugLine="X2.ConfigureDimensions(world.CreateVec2(WorldWidt";
_x2._configuredimensions /*String*/ (_world.CreateVec2((float) (_worldwidth/(double)2),(float) (_worldheight/(double)2)),_worldwidth);
 //BA.debugLineNum = 25;BA.debugLine="TileMap.Initialize(X2, File.DirAssets, \"map.json\"";
_tilemap._initialize /*String*/ (ba,_x2,__c.File.getDirAssets(),"map.json",(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(__c.Null)));
 //BA.debugLineNum = 26;BA.debugLine="TileMap.SetSingleTileDimensionsInMeters(WorldWidt";
_tilemap._setsingletiledimensionsinmeters /*String*/ ((float) (_worldwidth/(double)_tilemap._tilesperrow /*int*/ ),(float) (_worldheight/(double)_tilemap._tilespercolumn /*int*/ ));
 //BA.debugLineNum = 27;BA.debugLine="TileMap.PrepareObjectsDef(ObjectLayer)";
_tilemap._prepareobjectsdef /*String*/ (_objectlayer);
 //BA.debugLineNum = 29;BA.debugLine="X2.EnableDebugDraw";
_x2._enabledebugdraw /*String*/ ();
 //BA.debugLineNum = 30;BA.debugLine="End Sub";
return "";
}
public String  _resize() throws Exception{
 //BA.debugLineNum = 32;BA.debugLine="Public Sub Resize";
 //BA.debugLineNum = 33;BA.debugLine="X2.ImageViewResized";
_x2._imageviewresized /*String*/ ();
 //BA.debugLineNum = 34;BA.debugLine="End Sub";
return "";
}
public String  _tick(b4a.example.x2utils._x2gamestep _gs) throws Exception{
 //BA.debugLineNum = 45;BA.debugLine="Public Sub Tick (GS As X2GameStep)";
 //BA.debugLineNum = 47;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
if (BA.fastSubCompare(sub, "TICK"))
	return _tick((b4a.example.x2utils._x2gamestep) args[0]);
return BA.SubDelegator.SubNotFound;
}
}
