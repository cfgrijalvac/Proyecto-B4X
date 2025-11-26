package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class x2utils extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.example.x2utils");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.example.x2utils.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public b4a.example.x2utils._x2gamestep _gs = null;
public int _resumableindex = 0;
public anywheresoftware.b4a.objects.B4XViewWrapper _mtargetview = null;
public b4a.example.bitmapcreator _mainbc = null;
public anywheresoftware.b4a.objects.collections.List _futuretasks = null;
public float _loopspersecond = 0f;
public boolean _isrunning = false;
public b4a.example.game _mgame = null;
public anywheresoftware.b4a.objects.B2World _mworld = null;
public float _mbcpixelspermeter = 0f;
public b4a.example.x2spritegraphiccache _graphiccache = null;
public float _bmpsmoothscale = 0f;
public anywheresoftware.b4a.objects.B2AABB _screenaabb = null;
public boolean _drawing = false;
public int _targetfps = 0;
public b4a.example.bitmapcreator _transparent = null;
public float _timestepms = 0f;
public b4a.example.x2debugdraw _debugdraw = null;
public boolean _isdebugdrawenabled = false;
public b4a.example.x2soundpool _soundpool = null;
public boolean _islowfps = false;
public float _fps = 0f;
public long _lastdrawingtime = 0L;
public float _slowdownphysicsscale = 0f;
public int _sleeptime = 0;
public int _velocityiterations = 0;
public int _positioniterations = 0;
public anywheresoftware.b4a.objects.collections.List _lastdrawingtasks = null;
public anywheresoftware.b4a.objects.B2AABB _shapeaabb = null;
public anywheresoftware.b4a.objects.B2Transform _shapetransform = null;
public int _max_size = 0;
public anywheresoftware.b4a.objects.collections.List _emptylist = null;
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
public static class _x2gamestep{
public boolean IsInitialized;
public anywheresoftware.b4a.objects.collections.List BodiesToDelete;
public int GameTimeMs;
public boolean ShouldDraw;
public anywheresoftware.b4a.objects.collections.List DrawingTasks;
public void Initialize() {
IsInitialized = true;
BodiesToDelete = new anywheresoftware.b4a.objects.collections.List();
GameTimeMs = 0;
ShouldDraw = false;
DrawingTasks = new anywheresoftware.b4a.objects.collections.List();
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _x2bodiesfromcontact{
public boolean IsInitialized;
public b4a.example.x2bodywrapper ThisBody;
public b4a.example.x2bodywrapper OtherBody;
public int NormalSign;
public anywheresoftware.b4a.objects.B2Fixture ThisFixture;
public anywheresoftware.b4a.objects.B2Fixture OtherFixture;
public void Initialize() {
IsInitialized = true;
ThisBody = new b4a.example.x2bodywrapper();
OtherBody = new b4a.example.x2bodywrapper();
NormalSign = 0;
ThisFixture = new anywheresoftware.b4a.objects.B2Fixture();
OtherFixture = new anywheresoftware.b4a.objects.B2Fixture();
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _x2futuretask{
public boolean IsInitialized;
public Object Callback;
public String SubName;
public int GameTimeMs;
public Object Value;
public boolean Disabled;
public void Initialize() {
IsInitialized = true;
Callback = new Object();
SubName = "";
GameTimeMs = 0;
Value = new Object();
Disabled = false;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _x2scaledbitmap{
public boolean IsInitialized;
public anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper Bmp;
public float Scale;
public void Initialize() {
IsInitialized = true;
Bmp = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
Scale = 0f;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public String  _addfuturetask(Object _callback,String _subname,int _timetofirems,Object _value) throws Exception{
 //BA.debugLineNum = 420;BA.debugLine="Public Sub AddFutureTask (Callback As Object, SubN";
 //BA.debugLineNum = 421;BA.debugLine="AddFutureTask2(Callback, SubName, TimeToFireMs, V";
_addfuturetask2(_callback,_subname,_timetofirems,_value,__c.False);
 //BA.debugLineNum = 422;BA.debugLine="End Sub";
return "";
}
public String  _addfuturetask2(Object _callback,String _subname,int _timetofirems,Object _value,boolean _allowduplicates) throws Exception{
b4a.example.x2utils._x2futuretask _ft = null;
int _i = 0;
b4a.example.x2utils._x2futuretask _old = null;
 //BA.debugLineNum = 425;BA.debugLine="Public Sub AddFutureTask2 (Callback As Object, Sub";
 //BA.debugLineNum = 426;BA.debugLine="Dim ft As X2FutureTask";
_ft = new b4a.example.x2utils._x2futuretask();
 //BA.debugLineNum = 427;BA.debugLine="ft.Callback = Callback";
_ft.Callback /*Object*/  = _callback;
 //BA.debugLineNum = 428;BA.debugLine="ft.SubName = SubName";
_ft.SubName /*String*/  = _subname;
 //BA.debugLineNum = 429;BA.debugLine="ft.GameTimeMs = TimeToFireMs + gs.GameTimeMs";
_ft.GameTimeMs /*int*/  = (int) (_timetofirems+_gs.GameTimeMs /*int*/ );
 //BA.debugLineNum = 430;BA.debugLine="ft.Value = Value";
_ft.Value /*Object*/  = _value;
 //BA.debugLineNum = 431;BA.debugLine="For i = FutureTasks.Size - 1 To 0 Step -1";
{
final int step6 = -1;
final int limit6 = (int) (0);
_i = (int) (_futuretasks.getSize()-1) ;
for (;_i >= limit6 ;_i = _i + step6 ) {
 //BA.debugLineNum = 432;BA.debugLine="Dim old As X2FutureTask = FutureTasks.Get(i)";
_old = (b4a.example.x2utils._x2futuretask)(_futuretasks.Get(_i));
 //BA.debugLineNum = 433;BA.debugLine="If AllowDuplicates = False And old.Disabled = Fa";
if (_allowduplicates==__c.False && _old.Disabled /*boolean*/ ==__c.False && _old.GameTimeMs /*int*/ ==_ft.GameTimeMs /*int*/  && (_old.Callback /*Object*/ ).equals(_ft.Callback /*Object*/ ) && (_ft.SubName /*String*/ ).equals(_old.SubName /*String*/ )) { 
 //BA.debugLineNum = 434;BA.debugLine="old.Disabled = True";
_old.Disabled /*boolean*/  = __c.True;
 };
 //BA.debugLineNum = 436;BA.debugLine="If old.GameTimeMS > ft.GameTimeMs Then";
if (_old.GameTimeMs /*int*/ >_ft.GameTimeMs /*int*/ ) { 
 //BA.debugLineNum = 437;BA.debugLine="If i = FutureTasks.Size - 1 Then";
if (_i==_futuretasks.getSize()-1) { 
 //BA.debugLineNum = 438;BA.debugLine="FutureTasks.Add(ft)";
_futuretasks.Add((Object)(_ft));
 }else {
 //BA.debugLineNum = 440;BA.debugLine="FutureTasks.InsertAt(i + 1, ft)";
_futuretasks.InsertAt((int) (_i+1),(Object)(_ft));
 };
 //BA.debugLineNum = 442;BA.debugLine="Return";
if (true) return "";
 };
 }
};
 //BA.debugLineNum = 445;BA.debugLine="FutureTasks.InsertAt(0, ft)";
_futuretasks.InsertAt((int) (0),(Object)(_ft));
 //BA.debugLineNum = 446;BA.debugLine="End Sub";
return "";
}
public int  _b2angletodegrees(float _angle) throws Exception{
 //BA.debugLineNum = 270;BA.debugLine="Public Sub B2AngleToDegrees (Angle As Float) As In";
 //BA.debugLineNum = 271;BA.debugLine="Return Round(-Angle * 180 / cPI)";
if (true) return (int) (__c.Round(-_angle*180/(double)__c.cPI));
 //BA.debugLineNum = 272;BA.debugLine="End Sub";
return 0;
}
public String  _bc_bitmapready(anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp) throws Exception{
 //BA.debugLineNum = 193;BA.debugLine="Private Sub BC_BitmapReady (bmp As B4XBitmap)";
 //BA.debugLineNum = 203;BA.debugLine="Drawing = False";
_drawing = __c.False;
 //BA.debugLineNum = 204;BA.debugLine="FPS = Min((FPS * 20 + 1000 / (DateTime.Now - Last";
_fps = (float) (__c.Min((_fps*20+1000/(double)(__c.DateTime.getNow()-_lastdrawingtime))/(double)21,_targetfps));
 //BA.debugLineNum = 205;BA.debugLine="LastDrawingTime = DateTime.Now";
_lastdrawingtime = __c.DateTime.getNow();
 //BA.debugLineNum = 206;BA.debugLine="SetBitmapWithFitOrFill(mTargetView, bmp)";
_setbitmapwithfitorfill(_mtargetview,_bmp);
 //BA.debugLineNum = 207;BA.debugLine="mGame.DrawingComplete";
_mgame._drawingcomplete /*String*/ ();
 //BA.debugLineNum = 211;BA.debugLine="End Sub";
return "";
}
public float  _bcpixelstometers(int _pixels) throws Exception{
 //BA.debugLineNum = 349;BA.debugLine="Public Sub BCPixelsToMeters (Pixels As Int) As Flo";
 //BA.debugLineNum = 350;BA.debugLine="Return Pixels / mBCPixelsPerMeter";
if (true) return (float) (_pixels/(double)_mbcpixelspermeter);
 //BA.debugLineNum = 351;BA.debugLine="End Sub";
return 0f;
}
public b4a.example.bitmapcreator  _bitmaptobc(anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp,float _scale) throws Exception{
b4a.example.bitmapcreator _b2 = null;
 //BA.debugLineNum = 464;BA.debugLine="Public Sub BitmapToBC(bmp As B4XBitmap, Scale As F";
 //BA.debugLineNum = 465;BA.debugLine="Dim b2 As BitmapCreator";
_b2 = new b4a.example.bitmapcreator();
 //BA.debugLineNum = 466;BA.debugLine="b2.Initialize(bmp.Width / Scale, bmp.Height / Sca";
_b2._initialize(ba,(int) (_bmp.getWidth()/(double)_scale),(int) (_bmp.getHeight()/(double)_scale));
 //BA.debugLineNum = 467;BA.debugLine="b2.CopyPixelsFromBitmap(bmp)";
_b2._copypixelsfrombitmap(_bmp);
 //BA.debugLineNum = 468;BA.debugLine="Return b2";
if (true) return _b2;
 //BA.debugLineNum = 469;BA.debugLine="End Sub";
return null;
}
public b4a.example.bitmapcreator._compressedbc  _bitmaptocompressedbc(anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp,float _scale) throws Exception{
b4a.example.bitmapcreator _bc = null;
 //BA.debugLineNum = 472;BA.debugLine="Public Sub BitmapToCompressedBC (bmp As B4XBitmap,";
 //BA.debugLineNum = 473;BA.debugLine="Dim bc As BitmapCreator = BitmapToBC(bmp, Scale)";
_bc = _bitmaptobc(_bmp,_scale);
 //BA.debugLineNum = 474;BA.debugLine="Return bc.ExtractCompressedBC(bc.TargetRect, Grap";
if (true) return _bc._extractcompressedbc(_bc._targetrect,_graphiccache._cbccache /*b4a.example.bitmapcreator._internalcompressedbccache*/ );
 //BA.debugLineNum = 475;BA.debugLine="End Sub";
return null;
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 2;BA.debugLine="Private xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 3;BA.debugLine="Public gs As X2GameStep";
_gs = new b4a.example.x2utils._x2gamestep();
 //BA.debugLineNum = 4;BA.debugLine="Type X2GameStep (BodiesToDelete As List, GameTime";
;
 //BA.debugLineNum = 7;BA.debugLine="Type X2BodiesFromContact (ThisBody As X2BodyWrapp";
;
 //BA.debugLineNum = 9;BA.debugLine="Public ResumableIndex As Int";
_resumableindex = 0;
 //BA.debugLineNum = 10;BA.debugLine="Public mTargetView As B4XView 'Foreground ImageVi";
_mtargetview = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 11;BA.debugLine="Public MainBC As BitmapCreator  'Foreground BC";
_mainbc = new b4a.example.bitmapcreator();
 //BA.debugLineNum = 13;BA.debugLine="Type X2FutureTask (Callback As Object, SubName As";
;
 //BA.debugLineNum = 14;BA.debugLine="Private FutureTasks As List";
_futuretasks = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 15;BA.debugLine="Private LoopsPerSecond As Float";
_loopspersecond = 0f;
 //BA.debugLineNum = 16;BA.debugLine="Public IsRunning As Boolean";
_isrunning = false;
 //BA.debugLineNum = 17;BA.debugLine="Public mGame As Game";
_mgame = new b4a.example.game();
 //BA.debugLineNum = 18;BA.debugLine="Public mWorld As B2World";
_mworld = new anywheresoftware.b4a.objects.B2World();
 //BA.debugLineNum = 19;BA.debugLine="Public mBCPixelsPerMeter As Float";
_mbcpixelspermeter = 0f;
 //BA.debugLineNum = 20;BA.debugLine="Public GraphicCache As X2SpriteGraphicCache";
_graphiccache = new b4a.example.x2spritegraphiccache();
 //BA.debugLineNum = 21;BA.debugLine="Public const BmpSmoothScale As Float = 1 'no long";
_bmpsmoothscale = (float) (1);
 //BA.debugLineNum = 23;BA.debugLine="Public ScreenAABB As B2AABB";
_screenaabb = new anywheresoftware.b4a.objects.B2AABB();
 //BA.debugLineNum = 25;BA.debugLine="Type X2ScaledBitmap (Bmp As B4XBitmap, Scale As F";
;
 //BA.debugLineNum = 26;BA.debugLine="Private Drawing As Boolean";
_drawing = false;
 //BA.debugLineNum = 30;BA.debugLine="Public TargetFPS As Int = 60";
_targetfps = (int) (60);
 //BA.debugLineNum = 32;BA.debugLine="Public Transparent As BitmapCreator";
_transparent = new b4a.example.bitmapcreator();
 //BA.debugLineNum = 35;BA.debugLine="Public TimeStepMs As Float";
_timestepms = 0f;
 //BA.debugLineNum = 36;BA.debugLine="Public DebugDraw As X2DebugDraw";
_debugdraw = new b4a.example.x2debugdraw();
 //BA.debugLineNum = 37;BA.debugLine="Private IsDebugDrawEnabled As Boolean";
_isdebugdrawenabled = false;
 //BA.debugLineNum = 38;BA.debugLine="Public SoundPool As X2SoundPool";
_soundpool = new b4a.example.x2soundpool();
 //BA.debugLineNum = 40;BA.debugLine="Public IsLowFPS As Boolean";
_islowfps = false;
 //BA.debugLineNum = 41;BA.debugLine="Public FPS As Float";
_fps = 0f;
 //BA.debugLineNum = 42;BA.debugLine="Private LastDrawingTime As Long";
_lastdrawingtime = 0L;
 //BA.debugLineNum = 44;BA.debugLine="Public SlowDownPhysicsScale As Float = 1";
_slowdownphysicsscale = (float) (1);
 //BA.debugLineNum = 45;BA.debugLine="Private SleepTime As Int";
_sleeptime = 0;
 //BA.debugLineNum = 46;BA.debugLine="Public VelocityIterations As Int = 8";
_velocityiterations = (int) (8);
 //BA.debugLineNum = 47;BA.debugLine="Public PositionIterations As Int = 3";
_positioniterations = (int) (3);
 //BA.debugLineNum = 48;BA.debugLine="Public LastDrawingTasks As List";
_lastdrawingtasks = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 49;BA.debugLine="Public ShapeAABB As B2AABB";
_shapeaabb = new anywheresoftware.b4a.objects.B2AABB();
 //BA.debugLineNum = 53;BA.debugLine="Private ShapeTransform As B2Transform";
_shapetransform = new anywheresoftware.b4a.objects.B2Transform();
 //BA.debugLineNum = 57;BA.debugLine="Private const MAX_SIZE As Int = 700";
_max_size = (int) (700);
 //BA.debugLineNum = 59;BA.debugLine="Private EmptyList As List";
_emptylist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 60;BA.debugLine="End Sub";
return "";
}
public String  _configuredimensions(anywheresoftware.b4a.objects.B2Vec2 _centerpointinmeters,float _targetviewwidthinmeters) throws Exception{
 //BA.debugLineNum = 330;BA.debugLine="Public Sub ConfigureDimensions (CenterPointInMeter";
 //BA.debugLineNum = 331;BA.debugLine="mBCPixelsPerMeter = MainBC.mWidth / TargetViewWid";
_mbcpixelspermeter = (float) (_mainbc._mwidth/(double)_targetviewwidthinmeters);
 //BA.debugLineNum = 332;BA.debugLine="UpdateWorldCenter(CenterPointInMeters)";
_updateworldcenter(_centerpointinmeters);
 //BA.debugLineNum = 333;BA.debugLine="End Sub";
return "";
}
public String  _convertmillisecondstostring(long _t) throws Exception{
int _minutes = 0;
int _seconds = 0;
 //BA.debugLineNum = 543;BA.debugLine="Private Sub ConvertMillisecondsToString(t As Long)";
 //BA.debugLineNum = 544;BA.debugLine="Dim minutes As Int = t / DateTime.TicksPerMinut";
_minutes = (int) (_t/(double)__c.DateTime.TicksPerMinute);
 //BA.debugLineNum = 545;BA.debugLine="Dim seconds As Int = (t Mod DateTime.TicksPerMi";
_seconds = (int) ((_t%__c.DateTime.TicksPerMinute)/(double)__c.DateTime.TicksPerSecond);
 //BA.debugLineNum = 546;BA.debugLine="Return $\"$1.0{minutes}:$2.0{seconds}\"$";
if (true) return (""+__c.SmartStringFormatter("1.0",(Object)(_minutes))+":"+__c.SmartStringFormatter("2.0",(Object)(_seconds))+"");
 //BA.debugLineNum = 547;BA.debugLine="End Sub";
return "";
}
public b4a.example.x2bodywrapper  _createbodyandwrapper(anywheresoftware.b4a.objects.B2Body.B2BodyDef _bd,Object _delegate,String _name) throws Exception{
b4a.example.x2bodywrapper _wrapper = null;
 //BA.debugLineNum = 259;BA.debugLine="Public Sub CreateBodyAndWrapper (bd As B2BodyDef,";
 //BA.debugLineNum = 260;BA.debugLine="Dim wrapper As X2BodyWrapper";
_wrapper = new b4a.example.x2bodywrapper();
 //BA.debugLineNum = 261;BA.debugLine="wrapper.Initialize(mGame, Delegate, Name)";
_wrapper._initialize /*String*/ (ba,_mgame,_delegate,_name);
 //BA.debugLineNum = 262;BA.debugLine="wrapper.SetBody(mWorld.CreateBody(bd))";
_wrapper._setbody /*String*/ (_mworld.CreateBody(_bd));
 //BA.debugLineNum = 263;BA.debugLine="Return wrapper";
if (true) return _wrapper;
 //BA.debugLineNum = 264;BA.debugLine="End Sub";
return null;
}
public b4a.example.bitmapcreator._drawtask  _createdrawtaskfromcompressedbc(b4a.example.bitmapcreator._compressedbc _cbc,anywheresoftware.b4a.objects.B2Vec2 _bcposition,anywheresoftware.b4a.objects.B4XCanvas.B4XRect _srcrect) throws Exception{
b4a.example.bitmapcreator._drawtask _dt = null;
 //BA.debugLineNum = 525;BA.debugLine="Public Sub CreateDrawTaskFromCompressedBC (CBC As";
 //BA.debugLineNum = 526;BA.debugLine="Dim dt As DrawTask = MainBC.CreateDrawTask(CBC, S";
_dt = _mainbc._createdrawtask((Object)(_cbc),_srcrect,(int) (_bcposition.getX()-_srcrect.getWidth()/(double)2),(int) (_bcposition.getY()-_srcrect.getHeight()/(double)2),__c.False);
 //BA.debugLineNum = 528;BA.debugLine="dt.IsCompressedSource = True";
_dt.IsCompressedSource = __c.True;
 //BA.debugLineNum = 529;BA.debugLine="Return dt";
if (true) return _dt;
 //BA.debugLineNum = 530;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper  _createimmutablebitmap(anywheresoftware.b4a.objects.B4XCanvas _cvs) throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp = null;
anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper _b = null;
 //BA.debugLineNum = 533;BA.debugLine="Public Sub CreateImmutableBitmap (CVS As B4XCanvas";
 //BA.debugLineNum = 534;BA.debugLine="Dim bmp As B4XBitmap = CVS.CreateBitmap";
_bmp = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
_bmp = _cvs.CreateBitmap();
 //BA.debugLineNum = 536;BA.debugLine="Dim b As Bitmap";
_b = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper();
 //BA.debugLineNum = 537;BA.debugLine="b.Initialize3(bmp)";
_b.Initialize3((android.graphics.Bitmap)(_bmp.getObject()));
 //BA.debugLineNum = 538;BA.debugLine="bmp = b";
_bmp = (anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper(), (android.graphics.Bitmap)(_b.getObject()));
 //BA.debugLineNum = 540;BA.debugLine="Return bmp";
if (true) return _bmp;
 //BA.debugLineNum = 541;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.B2Vec2  _createvec2(float _x,float _y) throws Exception{
 //BA.debugLineNum = 520;BA.debugLine="Public Sub CreateVec2 (x As Float, y As Float) As";
 //BA.debugLineNum = 521;BA.debugLine="Return mWorld.CreateVec2 (x, y)";
if (true) return _mworld.CreateVec2(_x,_y);
 //BA.debugLineNum = 522;BA.debugLine="End Sub";
return null;
}
public float  _degreestob2angle(int _degrees) throws Exception{
 //BA.debugLineNum = 266;BA.debugLine="Public Sub DegreesToB2Angle (Degrees As Int) As Fl";
 //BA.debugLineNum = 267;BA.debugLine="Return -cPI / 180 * Degrees";
if (true) return (float) (-__c.cPI/(double)180*_degrees);
 //BA.debugLineNum = 268;BA.debugLine="End Sub";
return 0f;
}
public String  _enabledebugdraw() throws Exception{
 //BA.debugLineNum = 214;BA.debugLine="Public Sub EnableDebugDraw";
 //BA.debugLineNum = 215;BA.debugLine="If IsDebugDrawEnabled Then Return";
if (_isdebugdrawenabled) { 
if (true) return "";};
 //BA.debugLineNum = 216;BA.debugLine="DebugDraw.Initialize(mTargetView.Parent, Me)";
_debugdraw._initialize /*String*/ (ba,_mtargetview.getParent(),(b4a.example.x2utils)(this));
 //BA.debugLineNum = 217;BA.debugLine="IsDebugDrawEnabled = True";
_isdebugdrawenabled = __c.True;
 //BA.debugLineNum = 218;BA.debugLine="End Sub";
return "";
}
public b4a.example.x2utils._x2bodiesfromcontact  _getbodiesfromcontact(anywheresoftware.b4a.objects.B2Contact _contact,String _firstname) throws Exception{
b4a.example.x2bodywrapper _bw = null;
b4a.example.x2utils._x2bodiesfromcontact _bc = null;
 //BA.debugLineNum = 477;BA.debugLine="Public Sub GetBodiesFromContact (Contact As B2Cont";
 //BA.debugLineNum = 478;BA.debugLine="Dim bw As X2BodyWrapper = Contact.FixtureA.Body.T";
_bw = (b4a.example.x2bodywrapper)(_contact.getFixtureA().getBody().getTag());
 //BA.debugLineNum = 479;BA.debugLine="If bw = Null Or Contact.FixtureB.Body.Tag = Null";
if (_bw== null || _contact.getFixtureB().getBody().getTag()== null) { 
if (true) return (b4a.example.x2utils._x2bodiesfromcontact)(__c.Null);};
 //BA.debugLineNum = 480;BA.debugLine="If bw.Name = FirstName Then";
if ((_bw._name /*String*/ ).equals(_firstname)) { 
 //BA.debugLineNum = 481;BA.debugLine="Dim bc As X2BodiesFromContact";
_bc = new b4a.example.x2utils._x2bodiesfromcontact();
 //BA.debugLineNum = 482;BA.debugLine="bc.ThisBody = bw";
_bc.ThisBody /*b4a.example.x2bodywrapper*/  = _bw;
 //BA.debugLineNum = 483;BA.debugLine="bc.OtherBody = Contact.FixtureB.Body.Tag";
_bc.OtherBody /*b4a.example.x2bodywrapper*/  = (b4a.example.x2bodywrapper)(_contact.getFixtureB().getBody().getTag());
 //BA.debugLineNum = 484;BA.debugLine="bc.ThisFixture = Contact.FixtureA";
_bc.ThisFixture /*anywheresoftware.b4a.objects.B2Fixture*/  = _contact.getFixtureA();
 //BA.debugLineNum = 485;BA.debugLine="bc.OtherFixture = Contact.FixtureB";
_bc.OtherFixture /*anywheresoftware.b4a.objects.B2Fixture*/  = _contact.getFixtureB();
 //BA.debugLineNum = 486;BA.debugLine="bc.NormalSign = 1";
_bc.NormalSign /*int*/  = (int) (1);
 //BA.debugLineNum = 487;BA.debugLine="Return bc";
if (true) return _bc;
 }else {
 //BA.debugLineNum = 489;BA.debugLine="bw = Contact.FixtureB.Body.Tag";
_bw = (b4a.example.x2bodywrapper)(_contact.getFixtureB().getBody().getTag());
 //BA.debugLineNum = 490;BA.debugLine="If bw.Name = FirstName Then";
if ((_bw._name /*String*/ ).equals(_firstname)) { 
 //BA.debugLineNum = 491;BA.debugLine="Dim bc As X2BodiesFromContact";
_bc = new b4a.example.x2utils._x2bodiesfromcontact();
 //BA.debugLineNum = 492;BA.debugLine="bc.ThisBody = bw";
_bc.ThisBody /*b4a.example.x2bodywrapper*/  = _bw;
 //BA.debugLineNum = 493;BA.debugLine="bc.OtherBody = Contact.FixtureA.Body.Tag";
_bc.OtherBody /*b4a.example.x2bodywrapper*/  = (b4a.example.x2bodywrapper)(_contact.getFixtureA().getBody().getTag());
 //BA.debugLineNum = 494;BA.debugLine="bc.ThisFixture = Contact.FixtureB";
_bc.ThisFixture /*anywheresoftware.b4a.objects.B2Fixture*/  = _contact.getFixtureB();
 //BA.debugLineNum = 495;BA.debugLine="bc.OtherFixture = Contact.FixtureA";
_bc.OtherFixture /*anywheresoftware.b4a.objects.B2Fixture*/  = _contact.getFixtureA();
 //BA.debugLineNum = 496;BA.debugLine="bc.NormalSign = -1";
_bc.NormalSign /*int*/  = (int) (-1);
 //BA.debugLineNum = 497;BA.debugLine="Return bc";
if (true) return _bc;
 };
 };
 //BA.debugLineNum = 500;BA.debugLine="Return Null";
if (true) return (b4a.example.x2utils._x2bodiesfromcontact)(__c.Null);
 //BA.debugLineNum = 501;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.collections.List  _getbodiesintersectingwithworldpoint(anywheresoftware.b4a.objects.B2Vec2 _point) throws Exception{
anywheresoftware.b4a.objects.collections.Map _bodies = null;
anywheresoftware.b4a.objects.collections.List _res = null;
anywheresoftware.b4a.objects.B2Body _body = null;
anywheresoftware.b4a.objects.B2Fixture _f = null;
 //BA.debugLineNum = 589;BA.debugLine="Public Sub GetBodiesIntersectingWithWorldPoint (Po";
 //BA.debugLineNum = 590;BA.debugLine="ShapeAABB.BottomLeft.Set(Point.X, Point.Y)";
_shapeaabb.getBottomLeft().Set(_point.getX(),_point.getY());
 //BA.debugLineNum = 591;BA.debugLine="ShapeAABB.TopRight.Set(Point.X, Point.Y)";
_shapeaabb.getTopRight().Set(_point.getX(),_point.getY());
 //BA.debugLineNum = 592;BA.debugLine="Dim bodies As Map = mWorld.QueryAABBToMapOfBodies";
_bodies = new anywheresoftware.b4a.objects.collections.Map();
_bodies = _mworld.QueryAABBToMapOfBodies(_shapeaabb);
 //BA.debugLineNum = 593;BA.debugLine="If bodies.Size = 0 Then Return EmptyList";
if (_bodies.getSize()==0) { 
if (true) return _emptylist;};
 //BA.debugLineNum = 594;BA.debugLine="Dim res As List";
_res = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 595;BA.debugLine="res.Initialize";
_res.Initialize();
 //BA.debugLineNum = 596;BA.debugLine="For Each body As B2Body In bodies.Keys";
{
final anywheresoftware.b4a.BA.IterableList group7 = _bodies.Keys();
final int groupLen7 = group7.getSize()
;int index7 = 0;
;
for (; index7 < groupLen7;index7++){
_body = (anywheresoftware.b4a.objects.B2Body)(group7.Get(index7));
 //BA.debugLineNum = 597;BA.debugLine="Dim f As B2Fixture = body.FirstFixture";
_f = _body.getFirstFixture();
 //BA.debugLineNum = 598;BA.debugLine="Do While f <> Null";
while (_f!= null) {
 //BA.debugLineNum = 599;BA.debugLine="If f.Shape.TestPoint(body.Transform, Point) The";
if (_f.getShape().TestPoint(_body.getTransform(),_point)) { 
 //BA.debugLineNum = 600;BA.debugLine="res.Add(body.Tag)";
_res.Add(_body.getTag());
 //BA.debugLineNum = 601;BA.debugLine="Exit";
if (true) break;
 };
 //BA.debugLineNum = 603;BA.debugLine="f = f.NextFixture";
_f = _f.NextFixture();
 }
;
 }
};
 //BA.debugLineNum = 606;BA.debugLine="Return res";
if (true) return _res;
 //BA.debugLineNum = 607;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.collections.List  _getbodieswrappersbyids(anywheresoftware.b4a.objects.collections.List _listofids) throws Exception{
anywheresoftware.b4a.objects.collections.List _res = null;
anywheresoftware.b4a.objects.collections.List _bodies = null;
anywheresoftware.b4a.objects.B2Body _body = null;
b4a.example.x2bodywrapper _bw = null;
 //BA.debugLineNum = 575;BA.debugLine="Public Sub GetBodiesWrappersByIds(ListOfIds As Lis";
 //BA.debugLineNum = 576;BA.debugLine="Dim res As List";
_res = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 577;BA.debugLine="res.Initialize";
_res.Initialize();
 //BA.debugLineNum = 578;BA.debugLine="Dim bodies As List = mWorld.AllBodies";
_bodies = new anywheresoftware.b4a.objects.collections.List();
_bodies = _mworld.getAllBodies();
 //BA.debugLineNum = 579;BA.debugLine="For Each body As B2Body In bodies";
{
final anywheresoftware.b4a.BA.IterableList group4 = _bodies;
final int groupLen4 = group4.getSize()
;int index4 = 0;
;
for (; index4 < groupLen4;index4++){
_body = (anywheresoftware.b4a.objects.B2Body)(group4.Get(index4));
 //BA.debugLineNum = 580;BA.debugLine="Dim bw As X2BodyWrapper = body.Tag";
_bw = (b4a.example.x2bodywrapper)(_body.getTag());
 //BA.debugLineNum = 581;BA.debugLine="If ListOfIds.IndexOf(bw.Id) > -1 Then";
if (_listofids.IndexOf((Object)(_bw._id /*int*/ ))>-1) { 
 //BA.debugLineNum = 582;BA.debugLine="res.Add(bw)";
_res.Add((Object)(_bw));
 };
 }
};
 //BA.debugLineNum = 585;BA.debugLine="Return res";
if (true) return _res;
 //BA.debugLineNum = 586;BA.debugLine="End Sub";
return null;
}
public b4a.example.x2bodywrapper  _getbodywrapperbyid(int _id) throws Exception{
anywheresoftware.b4a.objects.collections.List _bodies = null;
anywheresoftware.b4a.objects.B2Body _body = null;
b4a.example.x2bodywrapper _bw = null;
 //BA.debugLineNum = 555;BA.debugLine="Public Sub GetBodyWrapperById (Id As Int) As X2Bod";
 //BA.debugLineNum = 556;BA.debugLine="Dim bodies As List = mWorld.AllBodies";
_bodies = new anywheresoftware.b4a.objects.collections.List();
_bodies = _mworld.getAllBodies();
 //BA.debugLineNum = 557;BA.debugLine="For Each body As B2Body In bodies";
{
final anywheresoftware.b4a.BA.IterableList group2 = _bodies;
final int groupLen2 = group2.getSize()
;int index2 = 0;
;
for (; index2 < groupLen2;index2++){
_body = (anywheresoftware.b4a.objects.B2Body)(group2.Get(index2));
 //BA.debugLineNum = 558;BA.debugLine="Dim bw As X2BodyWrapper = body.Tag";
_bw = (b4a.example.x2bodywrapper)(_body.getTag());
 //BA.debugLineNum = 559;BA.debugLine="If bw.Id = Id Then Return bw";
if (_bw._id /*int*/ ==_id) { 
if (true) return _bw;};
 }
};
 //BA.debugLineNum = 561;BA.debugLine="Return Null";
if (true) return (b4a.example.x2bodywrapper)(__c.Null);
 //BA.debugLineNum = 562;BA.debugLine="End Sub";
return null;
}
public b4a.example.x2bodywrapper  _getbodywrapperbyname(String _name) throws Exception{
anywheresoftware.b4a.objects.collections.List _bodies = null;
anywheresoftware.b4a.objects.B2Body _body = null;
b4a.example.x2bodywrapper _bw = null;
 //BA.debugLineNum = 565;BA.debugLine="Public Sub GetBodyWrapperByName (Name As String) A";
 //BA.debugLineNum = 566;BA.debugLine="Dim bodies As List = mWorld.AllBodies";
_bodies = new anywheresoftware.b4a.objects.collections.List();
_bodies = _mworld.getAllBodies();
 //BA.debugLineNum = 567;BA.debugLine="For Each body As B2Body In bodies";
{
final anywheresoftware.b4a.BA.IterableList group2 = _bodies;
final int groupLen2 = group2.getSize()
;int index2 = 0;
;
for (; index2 < groupLen2;index2++){
_body = (anywheresoftware.b4a.objects.B2Body)(group2.Get(index2));
 //BA.debugLineNum = 568;BA.debugLine="Dim bw As X2BodyWrapper = body.Tag";
_bw = (b4a.example.x2bodywrapper)(_body.getTag());
 //BA.debugLineNum = 569;BA.debugLine="If bw.Name = Name Then Return bw";
if ((_bw._name /*String*/ ).equals(_name)) { 
if (true) return _bw;};
 }
};
 //BA.debugLineNum = 571;BA.debugLine="Return Null";
if (true) return (b4a.example.x2bodywrapper)(__c.Null);
 //BA.debugLineNum = 572;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.B2Vec2  _getshapewidthandheight(anywheresoftware.b4a.objects.B2Shape.ConcreteB2Shape _shape) throws Exception{
 //BA.debugLineNum = 549;BA.debugLine="Public Sub GetShapeWidthAndHeight(Shape As B2Shape";
 //BA.debugLineNum = 550;BA.debugLine="Shape.ComputeAABB(ShapeAABB, ShapeTransform)";
_shape.ComputeAABB(_shapeaabb,_shapetransform);
 //BA.debugLineNum = 551;BA.debugLine="Return CreateVec2(ShapeAABB.Width, ShapeAABB.Heig";
if (true) return _createvec2(_shapeaabb.getWidth(),_shapeaabb.getHeight());
 //BA.debugLineNum = 552;BA.debugLine="End Sub";
return null;
}
public String  _imageviewresized() throws Exception{
 //BA.debugLineNum = 393;BA.debugLine="Public Sub ImageViewResized";
 //BA.debugLineNum = 394;BA.debugLine="If IsDebugDrawEnabled Then";
if (_isdebugdrawenabled) { 
 //BA.debugLineNum = 395;BA.debugLine="DebugDraw.Resize";
_debugdraw._resize /*String*/ ();
 };
 //BA.debugLineNum = 397;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba,b4a.example.game _mygame,anywheresoftware.b4a.objects.B4XViewWrapper _targetview,anywheresoftware.b4a.objects.B2World _world) throws Exception{
innerInitialize(_ba);
int _largedimension = 0;
float _sizescale = 0f;
 //BA.debugLineNum = 62;BA.debugLine="Public Sub Initialize (MyGame As Game, TargetView";
 //BA.debugLineNum = 63;BA.debugLine="ShapeAABB.Initialize";
_shapeaabb.Initialize();
 //BA.debugLineNum = 64;BA.debugLine="ShapeTransform.Initialize";
_shapetransform.Initialize();
 //BA.debugLineNum = 65;BA.debugLine="EmptyList.Initialize";
_emptylist.Initialize();
 //BA.debugLineNum = 66;BA.debugLine="mGame = MyGame";
_mgame = _mygame;
 //BA.debugLineNum = 67;BA.debugLine="mWorld = World";
_mworld = _world;
 //BA.debugLineNum = 68;BA.debugLine="mTargetView = TargetView";
_mtargetview = _targetview;
 //BA.debugLineNum = 69;BA.debugLine="Dim LargeDimension As Int = Max(mTargetView.Width";
_largedimension = (int) (__c.Max(_mtargetview.getWidth(),_mtargetview.getHeight())/(double)_xui.getScale());
 //BA.debugLineNum = 70;BA.debugLine="Dim SizeScale As Float = 1";
_sizescale = (float) (1);
 //BA.debugLineNum = 71;BA.debugLine="If LargeDimension > MAX_SIZE Then";
if (_largedimension>_max_size) { 
 //BA.debugLineNum = 72;BA.debugLine="SizeScale = LargeDimension / MAX_SIZE";
_sizescale = (float) (_largedimension/(double)_max_size);
 //BA.debugLineNum = 73;BA.debugLine="Log($\"Size scale: $1.2{SizeScale}\"$)";
__c.LogImpl("958458123",("Size scale: "+__c.SmartStringFormatter("1.2",(Object)(_sizescale))+""),0);
 };
 //BA.debugLineNum = 75;BA.debugLine="MainBC.Initialize(TargetView.Width / xui.Scale /";
_mainbc._initialize(ba,(int) (_targetview.getWidth()/(double)_xui.getScale()/(double)_sizescale),(int) (_targetview.getHeight()/(double)_xui.getScale()/(double)_sizescale));
 //BA.debugLineNum = 76;BA.debugLine="Transparent.Initialize(MainBC.mWidth, MainBC.mHei";
_transparent._initialize(ba,_mainbc._mwidth,_mainbc._mheight);
 //BA.debugLineNum = 77;BA.debugLine="ScreenAABB.Initialize";
_screenaabb.Initialize();
 //BA.debugLineNum = 78;BA.debugLine="GraphicCache.Initialize (Me)";
_graphiccache._initialize /*String*/ (ba,(b4a.example.x2utils)(this));
 //BA.debugLineNum = 79;BA.debugLine="SoundPool.Initialize";
_soundpool._initialize /*String*/ (ba);
 //BA.debugLineNum = 80;BA.debugLine="LastDrawingTasks.Initialize";
_lastdrawingtasks.Initialize();
 //BA.debugLineNum = 81;BA.debugLine="Reset";
_reset();
 //BA.debugLineNum = 82;BA.debugLine="End Sub";
return "";
}
public b4a.example.x2utils._x2scaledbitmap  _loadbmp(String _folder,String _filename,float _widthmeters,float _heightmeters,boolean _keepaspectratio) throws Exception{
 //BA.debugLineNum = 275;BA.debugLine="Public Sub LoadBmp (Folder As String, FileName As";
 //BA.debugLineNum = 276;BA.debugLine="Return LoadBmp2 (Folder, FileName, WidthMeters, H";
if (true) return _loadbmp2(_folder,_filename,_widthmeters,_heightmeters,_bmpsmoothscale,_keepaspectratio);
 //BA.debugLineNum = 277;BA.debugLine="End Sub";
return null;
}
public b4a.example.x2utils._x2scaledbitmap  _loadbmp2(String _folder,String _filename,float _widthmeters,float _heightmeters,float _bmpscale,boolean _keepaspectratio) throws Exception{
float _scale = 0f;
anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp = null;
b4a.example.x2utils._x2scaledbitmap _sb = null;
 //BA.debugLineNum = 281;BA.debugLine="Public Sub LoadBmp2 (Folder As String, FileName As";
 //BA.debugLineNum = 282;BA.debugLine="Dim Scale As Float = mBCPixelsPerMeter * BmpScale";
_scale = (float) (_mbcpixelspermeter*_bmpscale);
 //BA.debugLineNum = 283;BA.debugLine="Dim bmp As B4XBitmap = xui.LoadBitmapResize(Folde";
_bmp = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
_bmp = _xui.LoadBitmapResize(_folder,_filename,(int) (_widthmeters*_scale),(int) (_heightmeters*_scale),_keepaspectratio);
 //BA.debugLineNum = 284;BA.debugLine="Dim sb As X2ScaledBitmap";
_sb = new b4a.example.x2utils._x2scaledbitmap();
 //BA.debugLineNum = 285;BA.debugLine="sb.Bmp = bmp";
_sb.Bmp /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper*/  = _bmp;
 //BA.debugLineNum = 286;BA.debugLine="sb.Scale = BmpScale";
_sb.Scale /*float*/  = _bmpscale;
 //BA.debugLineNum = 287;BA.debugLine="Return sb";
if (true) return _sb;
 //BA.debugLineNum = 288;BA.debugLine="End Sub";
return null;
}
public void  _mainloop() throws Exception{
ResumableSub_MainLoop rsub = new ResumableSub_MainLoop(this);
rsub.resume(ba, null);
}
public static class ResumableSub_MainLoop extends BA.ResumableSub {
public ResumableSub_MainLoop(b4a.example.x2utils parent) {
this.parent = parent;
}
b4a.example.x2utils parent;
int _myindex = 0;
int _skippedframes = 0;
b4a.example.bitmapcreator._drawtask _transparenttask = null;
int _counter = 0;
long _startlooptime = 0L;
anywheresoftware.b4a.objects.collections.List _tasks = null;
boolean _nondrawingiteration = false;
anywheresoftware.b4a.objects.collections.Map _visiblebodies = null;
anywheresoftware.b4a.objects.collections.List _allbodies = null;
anywheresoftware.b4a.objects.B2Body _body = null;
b4a.example.x2bodywrapper _bw = null;
String _stats = "";
anywheresoftware.b4a.BA.IterableList group35;
int index35;
int groupLen35;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 85;BA.debugLine="ResumableIndex = ResumableIndex + 1";
parent._resumableindex = (int) (parent._resumableindex+1);
 //BA.debugLineNum = 86;BA.debugLine="Log($\"*** MainLoop starting. ResumableIndex = ${R";
parent.__c.LogImpl("958523650",("*** MainLoop starting. ResumableIndex = "+parent.__c.SmartStringFormatter("",(Object)(parent._resumableindex))+""),0);
 //BA.debugLineNum = 87;BA.debugLine="Dim MyIndex As Int = ResumableIndex";
_myindex = parent._resumableindex;
 //BA.debugLineNum = 88;BA.debugLine="Dim SkippedFrames As Int";
_skippedframes = 0;
 //BA.debugLineNum = 89;BA.debugLine="LastDrawingTime = DateTime.Now";
parent._lastdrawingtime = parent.__c.DateTime.getNow();
 //BA.debugLineNum = 90;BA.debugLine="FPS = TargetFPS";
parent._fps = (float) (parent._targetfps);
 //BA.debugLineNum = 91;BA.debugLine="Dim TransparentTask As DrawTask = MainBC.CreateDr";
_transparenttask = parent._mainbc._createdrawtask((Object)(parent._transparent),parent._transparent._targetrect,(int) (0),(int) (0),parent.__c.True);
 //BA.debugLineNum = 92;BA.debugLine="Dim counter As Int";
_counter = 0;
 //BA.debugLineNum = 93;BA.debugLine="Do While MyIndex = ResumableIndex";
if (true) break;

case 1:
//do while
this.state = 52;
while (_myindex==parent._resumableindex) {
this.state = 3;
if (true) break;
}
if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 94;BA.debugLine="Dim StartLoopTime As Long = DateTime.Now";
_startlooptime = parent.__c.DateTime.getNow();
 //BA.debugLineNum = 96;BA.debugLine="Dim tasks As List";
_tasks = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 97;BA.debugLine="tasks.Initialize";
_tasks.Initialize();
 //BA.debugLineNum = 98;BA.debugLine="tasks.Add(TransparentTask)";
_tasks.Add((Object)(_transparenttask));
 //BA.debugLineNum = 99;BA.debugLine="gs.DrawingTasks = tasks";
parent._gs.DrawingTasks /*anywheresoftware.b4a.objects.collections.List*/  = _tasks;
 //BA.debugLineNum = 100;BA.debugLine="gs.BodiesToDelete.Clear";
parent._gs.BodiesToDelete /*anywheresoftware.b4a.objects.collections.List*/ .Clear();
 //BA.debugLineNum = 102;BA.debugLine="Dim NonDrawingIteration As Boolean";
_nondrawingiteration = false;
 //BA.debugLineNum = 103;BA.debugLine="If LoopsPerSecond < TargetFPS - 6 Then";
if (true) break;

case 4:
//if
this.state = 13;
if (parent._loopspersecond<parent._targetfps-6) { 
this.state = 6;
}else {
this.state = 12;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 104;BA.debugLine="If IsLowFPS = False Then";
if (true) break;

case 7:
//if
this.state = 10;
if (parent._islowfps==parent.__c.False) { 
this.state = 9;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 105;BA.debugLine="LoopsPerSecond = -1000000";
parent._loopspersecond = (float) (-1000000);
 //BA.debugLineNum = 106;BA.debugLine="IsLowFPS = True";
parent._islowfps = parent.__c.True;
 if (true) break;

case 10:
//C
this.state = 13;
;
 //BA.debugLineNum = 108;BA.debugLine="NonDrawingIteration = counter Mod 2 = 0";
_nondrawingiteration = _counter%2==0;
 if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 110;BA.debugLine="IsLowFPS = False";
parent._islowfps = parent.__c.False;
 if (true) break;

case 13:
//C
this.state = 14;
;
 //BA.debugLineNum = 112;BA.debugLine="gs.ShouldDraw = Not(NonDrawingIteration Or Drawi";
parent._gs.ShouldDraw /*boolean*/  = parent.__c.Not(_nondrawingiteration || parent._drawing==parent.__c.True);
 //BA.debugLineNum = 113;BA.debugLine="If mGame.BeforeTimeStep(gs) = True Then";
if (true) break;

case 14:
//if
this.state = 17;
if (parent._mgame._beforetimestep /*boolean*/ (parent._gs)==parent.__c.True) { 
this.state = 16;
}if (true) break;

case 16:
//C
this.state = 17;
 //BA.debugLineNum = 114;BA.debugLine="IsRunning = False";
parent._isrunning = parent.__c.False;
 //BA.debugLineNum = 115;BA.debugLine="Exit";
this.state = 52;
if (true) break;
 if (true) break;

case 17:
//C
this.state = 18;
;
 //BA.debugLineNum = 120;BA.debugLine="mWorld.TimeStep(TimeStepMs / 1000, VelocityItera";
parent._mworld.TimeStep((float) (parent._timestepms/(double)1000),parent._velocityiterations,parent._positioniterations);
 //BA.debugLineNum = 126;BA.debugLine="mGame.Tick(gs)";
parent._mgame._tick /*String*/ (parent._gs);
 //BA.debugLineNum = 127;BA.debugLine="Dim VisibleBodies As Map = mWorld.QueryAABBToMap";
_visiblebodies = new anywheresoftware.b4a.objects.collections.Map();
_visiblebodies = parent._mworld.QueryAABBToMapOfBodies(parent._screenaabb);
 //BA.debugLineNum = 128;BA.debugLine="Dim AllBodies As List = mWorld.AllBodies";
_allbodies = new anywheresoftware.b4a.objects.collections.List();
_allbodies = parent._mworld.getAllBodies();
 //BA.debugLineNum = 129;BA.debugLine="For Each body As B2Body In AllBodies";
if (true) break;

case 18:
//for
this.state = 33;
group35 = _allbodies;
index35 = 0;
groupLen35 = group35.getSize();
this.state = 53;
if (true) break;

case 53:
//C
this.state = 33;
if (index35 < groupLen35) {
this.state = 20;
_body = (anywheresoftware.b4a.objects.B2Body)(group35.Get(index35));}
if (true) break;

case 54:
//C
this.state = 53;
index35++;
if (true) break;

case 20:
//C
this.state = 21;
 //BA.debugLineNum = 130;BA.debugLine="Dim bw As X2BodyWrapper = body.Tag";
_bw = (b4a.example.x2bodywrapper)(_body.getTag());
 //BA.debugLineNum = 131;BA.debugLine="bw.IsVisible = VisibleBodies.ContainsKey(body)";
_bw._isvisible /*boolean*/  = _visiblebodies.ContainsKey((Object)(_body));
 //BA.debugLineNum = 132;BA.debugLine="If bw.IsVisible Then";
if (true) break;

case 21:
//if
this.state = 32;
if (_bw._isvisible /*boolean*/ ) { 
this.state = 23;
}else {
this.state = 25;
}if (true) break;

case 23:
//C
this.state = 32;
 //BA.debugLineNum = 133;BA.debugLine="bw.Tick(gs)";
_bw._tick /*String*/ (parent._gs);
 if (true) break;

case 25:
//C
this.state = 26;
 //BA.debugLineNum = 135;BA.debugLine="If bw.TickIfInvisible Then";
if (true) break;

case 26:
//if
this.state = 31;
if (_bw._tickifinvisible /*boolean*/ ) { 
this.state = 28;
}else if(_bw._destroyifinvisible /*boolean*/ ) { 
this.state = 30;
}if (true) break;

case 28:
//C
this.state = 31;
 //BA.debugLineNum = 136;BA.debugLine="bw.Tick(gs)";
_bw._tick /*String*/ (parent._gs);
 if (true) break;

case 30:
//C
this.state = 31;
 //BA.debugLineNum = 138;BA.debugLine="bw.Delete(gs)";
_bw._delete /*String*/ (parent._gs);
 if (true) break;

case 31:
//C
this.state = 32;
;
 if (true) break;

case 32:
//C
this.state = 54;
;
 if (true) break;
if (true) break;

case 33:
//C
this.state = 34;
;
 //BA.debugLineNum = 146;BA.debugLine="RunFutureTasks";
parent._runfuturetasks();
 //BA.debugLineNum = 147;BA.debugLine="RemoveDeletedBodies";
parent._removedeletedbodies();
 //BA.debugLineNum = 148;BA.debugLine="If gs.ShouldDraw Then";
if (true) break;

case 34:
//if
this.state = 43;
if (parent._gs.ShouldDraw /*boolean*/ ) { 
this.state = 36;
}else if(_nondrawingiteration==parent.__c.False) { 
this.state = 42;
}if (true) break;

case 36:
//C
this.state = 37;
 //BA.debugLineNum = 149;BA.debugLine="Drawing = True";
parent._drawing = parent.__c.True;
 //BA.debugLineNum = 150;BA.debugLine="If IsDebugDrawEnabled Then";
if (true) break;

case 37:
//if
this.state = 40;
if (parent._isdebugdrawenabled) { 
this.state = 39;
}if (true) break;

case 39:
//C
this.state = 40;
 //BA.debugLineNum = 151;BA.debugLine="DebugDraw.Draw(gs, VisibleBodies)";
parent._debugdraw._draw /*String*/ (parent._gs,_visiblebodies);
 if (true) break;

case 40:
//C
this.state = 43;
;
 //BA.debugLineNum = 153;BA.debugLine="gs.DrawingTasks.AddAll(LastDrawingTasks)";
parent._gs.DrawingTasks /*anywheresoftware.b4a.objects.collections.List*/ .AddAll(parent._lastdrawingtasks);
 //BA.debugLineNum = 158;BA.debugLine="MainBC.DrawBitmapCreatorsAsync(Me, \"BC\", gs.Dra";
parent._mainbc._drawbitmapcreatorsasync(parent,"BC",parent._gs.DrawingTasks /*anywheresoftware.b4a.objects.collections.List*/ );
 if (true) break;

case 42:
//C
this.state = 43;
 //BA.debugLineNum = 160;BA.debugLine="Log(\"skipping frame!!!\")";
parent.__c.LogImpl("958523724","skipping frame!!!",0);
 //BA.debugLineNum = 161;BA.debugLine="SkippedFrames = SkippedFrames + 1";
_skippedframes = (int) (_skippedframes+1);
 //BA.debugLineNum = 162;BA.debugLine="LoopsPerSecond = LoopsPerSecond - 1";
parent._loopspersecond = (float) (parent._loopspersecond-1);
 if (true) break;

case 43:
//C
this.state = 44;
;
 //BA.debugLineNum = 164;BA.debugLine="LastDrawingTasks.Clear";
parent._lastdrawingtasks.Clear();
 //BA.debugLineNum = 165;BA.debugLine="counter = counter + 1";
_counter = (int) (_counter+1);
 //BA.debugLineNum = 166;BA.debugLine="If mGame.lblStats.IsInitialized And mGame.lblSta";
if (true) break;

case 44:
//if
this.state = 51;
if (parent._mgame._lblstats /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .IsInitialized() && parent._mgame._lblstats /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getVisible()) { 
this.state = 46;
}if (true) break;

case 46:
//C
this.state = 47;
 //BA.debugLineNum = 167;BA.debugLine="Dim Stats As String = $\"FPS: ${NumberFormat(FPS";
_stats = ("FPS: "+parent.__c.SmartStringFormatter("",(Object)(parent.__c.NumberFormat(parent._fps,(int) (0),(int) (0))))+", Time: "+parent.__c.SmartStringFormatter("",(Object)(parent._convertmillisecondstostring((long) (parent._gs.GameTimeMs /*int*/ ))))+"");
 //BA.debugLineNum = 168;BA.debugLine="Stats = Stats & $\", Bodies: ${AllBodies.Size},";
_stats = _stats+(", Bodies: "+parent.__c.SmartStringFormatter("",(Object)(_allbodies.getSize()))+", ScreenAABB: ("+parent.__c.SmartStringFormatter("1.1",(Object)(parent._screenaabb.getBottomLeft().getX()))+","+parent.__c.SmartStringFormatter("1.1",(Object)(parent._screenaabb.getBottomLeft().getY()))+")-("+parent.__c.SmartStringFormatter("1.1",(Object)(parent._screenaabb.getTopRight().getX()))+","+parent.__c.SmartStringFormatter("1.1",(Object)(parent._screenaabb.getTopRight().getY()))+")");
 //BA.debugLineNum = 169;BA.debugLine="If IsDebugDrawEnabled Then";
if (true) break;

case 47:
//if
this.state = 50;
if (parent._isdebugdrawenabled) { 
this.state = 49;
}if (true) break;

case 49:
//C
this.state = 50;
 //BA.debugLineNum = 170;BA.debugLine="Stats = Stats & \", DebugDraw!\"";
_stats = _stats+", DebugDraw!";
 if (true) break;

case 50:
//C
this.state = 51;
;
 //BA.debugLineNum = 175;BA.debugLine="mGame.lblStats.Text = Stats";
parent._mgame._lblstats /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .setText(BA.ObjectToCharSequence(_stats));
 if (true) break;

case 51:
//C
this.state = 1;
;
 //BA.debugLineNum = 177;BA.debugLine="gs.ShouldDraw = False";
parent._gs.ShouldDraw /*boolean*/  = parent.__c.False;
 //BA.debugLineNum = 182;BA.debugLine="Sleep(Max(SleepTime - (DateTime.Now - StartLoopT";
parent.__c.Sleep(ba,this,(int) (parent.__c.Max(parent._sleeptime-(parent.__c.DateTime.getNow()-_startlooptime),7)));
this.state = 55;
return;
case 55:
//C
this.state = 1;
;
 //BA.debugLineNum = 186;BA.debugLine="LoopsPerSecond = (LoopsPerSecond * 20 + 1000/(Da";
parent._loopspersecond = (float) ((parent._loopspersecond*20+1000/(double)(parent.__c.DateTime.getNow()-_startlooptime))/(double)21);
 //BA.debugLineNum = 187;BA.debugLine="gs.GameTimeMs = gs.GameTimeMs + TimeStepMs";
parent._gs.GameTimeMs /*int*/  = (int) (parent._gs.GameTimeMs /*int*/ +parent._timestepms);
 if (true) break;

case 52:
//C
this.state = -1;
;
 //BA.debugLineNum = 189;BA.debugLine="Log($\"*** Exiting MainLoop. MyIndex = ${MyIndex}\"";
parent.__c.LogImpl("958523753",("*** Exiting MainLoop. MyIndex = "+parent.__c.SmartStringFormatter("",(Object)(_myindex))+""),0);
 //BA.debugLineNum = 190;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public int  _meterstobcpixels(float _meters) throws Exception{
 //BA.debugLineNum = 344;BA.debugLine="Public Sub MetersToBCPixels (Meters As Float) As I";
 //BA.debugLineNum = 345;BA.debugLine="Return Round(Meters * mBCPixelsPerMeter)";
if (true) return (int) (__c.Round(_meters*_mbcpixelspermeter));
 //BA.debugLineNum = 346;BA.debugLine="End Sub";
return 0;
}
public float  _modfloat(float _dividend,float _divisor) throws Exception{
 //BA.debugLineNum = 511;BA.debugLine="Public Sub ModFloat (Dividend As Float, Divisor As";
 //BA.debugLineNum = 515;BA.debugLine="Return Dividend Mod Divisor";
if (true) return (float) (_dividend%_divisor);
 //BA.debugLineNum = 517;BA.debugLine="End Sub";
return 0f;
}
public b4a.example.bitmapcreator  _nearestneighborresize(b4a.example.bitmapcreator _source,anywheresoftware.b4a.objects.B4XCanvas.B4XRect _srcrect,float _width,float _height,boolean _keepaspectratio) throws Exception{
b4a.example.bitmapcreator _bc = null;
float _ratiow = 0f;
float _ratioh = 0f;
float _ratio = 0f;
 //BA.debugLineNum = 609;BA.debugLine="Public Sub NearestNeighborResize (Source As Bitmap";
 //BA.debugLineNum = 610;BA.debugLine="Dim bc As BitmapCreator";
_bc = new b4a.example.bitmapcreator();
 //BA.debugLineNum = 611;BA.debugLine="If KeepAspectRatio Then";
if (_keepaspectratio) { 
 //BA.debugLineNum = 612;BA.debugLine="Dim RatioW As Float = SrcRect.Width / Width";
_ratiow = (float) (_srcrect.getWidth()/(double)_width);
 //BA.debugLineNum = 613;BA.debugLine="Dim RatioH As Float = SrcRect.Height / Height";
_ratioh = (float) (_srcrect.getHeight()/(double)_height);
 //BA.debugLineNum = 614;BA.debugLine="Dim ratio As Float = Max(RatioH, RatioW)";
_ratio = (float) (__c.Max(_ratioh,_ratiow));
 //BA.debugLineNum = 615;BA.debugLine="Width = SrcRect.Width / ratio";
_width = (float) (_srcrect.getWidth()/(double)_ratio);
 //BA.debugLineNum = 616;BA.debugLine="Height = SrcRect.Height / ratio";
_height = (float) (_srcrect.getHeight()/(double)_ratio);
 };
 //BA.debugLineNum = 618;BA.debugLine="Width = Round(Width)";
_width = (float) (__c.Round(_width));
 //BA.debugLineNum = 619;BA.debugLine="Height = Round(Height)";
_height = (float) (__c.Round(_height));
 //BA.debugLineNum = 620;BA.debugLine="bc.Initialize(Width, Height)";
_bc._initialize(ba,(int) (_width),(int) (_height));
 //BA.debugLineNum = 621;BA.debugLine="GraphicCache.DrawBitmapCreatorFlipped(bc, Source,";
_graphiccache._drawbitmapcreatorflipped /*String*/ (_bc,_source,(float) (_width/(double)_srcrect.getWidth()),(float) (_height/(double)_srcrect.getHeight()),_srcrect,__c.False,__c.False,__c.False);
 //BA.debugLineNum = 622;BA.debugLine="Return bc";
if (true) return _bc;
 //BA.debugLineNum = 623;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.collections.List  _readsprites(anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp,int _rows,int _columns,float _widthmeters,float _heightmeters) throws Exception{
anywheresoftware.b4a.objects.collections.List _res = null;
float _scale = 0f;
int _rowheight = 0;
int _columnwidth = 0;
int _r = 0;
int _c = 0;
anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _b = null;
b4a.example.x2utils._x2scaledbitmap _sb = null;
 //BA.debugLineNum = 291;BA.debugLine="Public Sub ReadSprites (Bmp As B4XBitmap, Rows As";
 //BA.debugLineNum = 292;BA.debugLine="Dim res As List";
_res = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 293;BA.debugLine="res.Initialize";
_res.Initialize();
 //BA.debugLineNum = 294;BA.debugLine="Dim scale As Float = mBCPixelsPerMeter * BmpSmoot";
_scale = (float) (_mbcpixelspermeter*_bmpsmoothscale);
 //BA.debugLineNum = 295;BA.debugLine="Dim RowHeight As Int = Bmp.Height / Rows";
_rowheight = (int) (_bmp.getHeight()/(double)_rows);
 //BA.debugLineNum = 296;BA.debugLine="Dim ColumnWidth As Int = Bmp.Width / Columns";
_columnwidth = (int) (_bmp.getWidth()/(double)_columns);
 //BA.debugLineNum = 297;BA.debugLine="For r = 0 To Rows - 1";
{
final int step6 = 1;
final int limit6 = (int) (_rows-1);
_r = (int) (0) ;
for (;_r <= limit6 ;_r = _r + step6 ) {
 //BA.debugLineNum = 298;BA.debugLine="For c = 0 To Columns - 1";
{
final int step7 = 1;
final int limit7 = (int) (_columns-1);
_c = (int) (0) ;
for (;_c <= limit7 ;_c = _c + step7 ) {
 //BA.debugLineNum = 299;BA.debugLine="Dim b As B4XBitmap = Bmp.Crop(ColumnWidth * c,";
_b = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
_b = _bmp.Crop((int) (_columnwidth*_c),(int) (_rowheight*_r),_columnwidth,_rowheight).Resize((int) (_widthmeters*_scale),(int) (_heightmeters*_scale),__c.False);
 //BA.debugLineNum = 300;BA.debugLine="Dim sb As X2ScaledBitmap";
_sb = new b4a.example.x2utils._x2scaledbitmap();
 //BA.debugLineNum = 301;BA.debugLine="sb.Bmp = b";
_sb.Bmp /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper*/  = _b;
 //BA.debugLineNum = 302;BA.debugLine="sb.Scale = BmpSmoothScale";
_sb.Scale /*float*/  = _bmpsmoothscale;
 //BA.debugLineNum = 303;BA.debugLine="res.Add(sb)";
_res.Add((Object)(_sb));
 }
};
 }
};
 //BA.debugLineNum = 306;BA.debugLine="Return res";
if (true) return _res;
 //BA.debugLineNum = 307;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.collections.List  _readspritesbcs(b4a.example.bitmapcreator _source,int _rows,int _columns,float _widthmeters,float _heightmeters) throws Exception{
anywheresoftware.b4a.objects.collections.List _res = null;
float _scale = 0f;
int _rowheight = 0;
int _columnwidth = 0;
anywheresoftware.b4a.objects.B4XCanvas.B4XRect _rect = null;
int _r = 0;
int _c = 0;
 //BA.debugLineNum = 309;BA.debugLine="Public Sub ReadSpritesBCs (Source As BitmapCreator";
 //BA.debugLineNum = 310;BA.debugLine="Dim res As List";
_res = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 311;BA.debugLine="res.Initialize";
_res.Initialize();
 //BA.debugLineNum = 312;BA.debugLine="Dim scale As Float = mBCPixelsPerMeter * BmpSmoot";
_scale = (float) (_mbcpixelspermeter*_bmpsmoothscale);
 //BA.debugLineNum = 313;BA.debugLine="Dim RowHeight As Int = Source.mHeight / Rows";
_rowheight = (int) (_source._mheight/(double)_rows);
 //BA.debugLineNum = 314;BA.debugLine="Dim ColumnWidth As Int = Source.mWidth / Columns";
_columnwidth = (int) (_source._mwidth/(double)_columns);
 //BA.debugLineNum = 315;BA.debugLine="Dim rect As B4XRect";
_rect = new anywheresoftware.b4a.objects.B4XCanvas.B4XRect();
 //BA.debugLineNum = 316;BA.debugLine="rect.Initialize(0, 0, 0, 0)";
_rect.Initialize((float) (0),(float) (0),(float) (0),(float) (0));
 //BA.debugLineNum = 317;BA.debugLine="For r = 0 To Rows - 1";
{
final int step8 = 1;
final int limit8 = (int) (_rows-1);
_r = (int) (0) ;
for (;_r <= limit8 ;_r = _r + step8 ) {
 //BA.debugLineNum = 318;BA.debugLine="For c = 0 To Columns - 1";
{
final int step9 = 1;
final int limit9 = (int) (_columns-1);
_c = (int) (0) ;
for (;_c <= limit9 ;_c = _c + step9 ) {
 //BA.debugLineNum = 319;BA.debugLine="rect.Left = ColumnWidth * c";
_rect.setLeft((float) (_columnwidth*_c));
 //BA.debugLineNum = 320;BA.debugLine="rect.Top = RowHeight * r";
_rect.setTop((float) (_rowheight*_r));
 //BA.debugLineNum = 321;BA.debugLine="rect.Width = ColumnWidth";
_rect.setWidth((float) (_columnwidth));
 //BA.debugLineNum = 322;BA.debugLine="rect.Height = RowHeight";
_rect.setHeight((float) (_rowheight));
 //BA.debugLineNum = 323;BA.debugLine="res.Add(NearestNeighborResize(Source, rect, Wid";
_res.Add((Object)(_nearestneighborresize(_source,_rect,(float) (_widthmeters*_scale),(float) (_heightmeters*_scale),__c.False)));
 }
};
 }
};
 //BA.debugLineNum = 326;BA.debugLine="Return res";
if (true) return _res;
 //BA.debugLineNum = 327;BA.debugLine="End Sub";
return null;
}
public String  _removedeletedbodies() throws Exception{
anywheresoftware.b4a.objects.B2Body _body = null;
b4a.example.x2bodywrapper _bw = null;
 //BA.debugLineNum = 353;BA.debugLine="Private Sub RemoveDeletedBodies";
 //BA.debugLineNum = 354;BA.debugLine="For Each body As B2Body In gs.BodiesToDelete";
{
final anywheresoftware.b4a.BA.IterableList group1 = _gs.BodiesToDelete /*anywheresoftware.b4a.objects.collections.List*/ ;
final int groupLen1 = group1.getSize()
;int index1 = 0;
;
for (; index1 < groupLen1;index1++){
_body = (anywheresoftware.b4a.objects.B2Body)(group1.Get(index1));
 //BA.debugLineNum = 355;BA.debugLine="If body.Tag Is X2BodyWrapper Then";
if (_body.getTag() instanceof b4a.example.x2bodywrapper) { 
 //BA.debugLineNum = 356;BA.debugLine="Dim bw As X2BodyWrapper = body.Tag";
_bw = (b4a.example.x2bodywrapper)(_body.getTag());
 //BA.debugLineNum = 357;BA.debugLine="bw.Body.Tag = Null";
_bw._body /*anywheresoftware.b4a.objects.B2Body*/ .setTag(__c.Null);
 //BA.debugLineNum = 358;BA.debugLine="bw.Body = Null";
_bw._body /*anywheresoftware.b4a.objects.B2Body*/  = (anywheresoftware.b4a.objects.B2Body)(__c.Null);
 };
 //BA.debugLineNum = 360;BA.debugLine="mWorld.DestroyBody(body)";
_mworld.DestroyBody(_body);
 }
};
 //BA.debugLineNum = 362;BA.debugLine="End Sub";
return "";
}
public String  _removefuturetasks(Object _callback,String _subname) throws Exception{
int _i = 0;
b4a.example.x2utils._x2futuretask _ft = null;
 //BA.debugLineNum = 449;BA.debugLine="Public Sub RemoveFutureTasks (Callback As Object,";
 //BA.debugLineNum = 450;BA.debugLine="Dim i As Int = 0";
_i = (int) (0);
 //BA.debugLineNum = 451;BA.debugLine="Do While i < FutureTasks.Size";
while (_i<_futuretasks.getSize()) {
 //BA.debugLineNum = 452;BA.debugLine="Dim ft As X2FutureTask = FutureTasks.Get(i)";
_ft = (b4a.example.x2utils._x2futuretask)(_futuretasks.Get(_i));
 //BA.debugLineNum = 453;BA.debugLine="If ft.Callback = Callback And ft.SubName = SubNa";
if ((_ft.Callback /*Object*/ ).equals(_callback) && (_ft.SubName /*String*/ ).equals(_subname)) { 
 //BA.debugLineNum = 454;BA.debugLine="FutureTasks.RemoveAt(i)";
_futuretasks.RemoveAt(_i);
 //BA.debugLineNum = 455;BA.debugLine="Continue";
if (true) continue;
 };
 //BA.debugLineNum = 457;BA.debugLine="i = i + 1";
_i = (int) (_i+1);
 }
;
 //BA.debugLineNum = 459;BA.debugLine="End Sub";
return "";
}
public String  _reset() throws Exception{
anywheresoftware.b4a.objects.B2Body _b = null;
 //BA.debugLineNum = 221;BA.debugLine="Public Sub Reset";
 //BA.debugLineNum = 222;BA.debugLine="For Each b As B2Body In mWorld.AllBodies";
{
final anywheresoftware.b4a.BA.IterableList group1 = _mworld.getAllBodies();
final int groupLen1 = group1.getSize()
;int index1 = 0;
;
for (; index1 < groupLen1;index1++){
_b = (anywheresoftware.b4a.objects.B2Body)(group1.Get(index1));
 //BA.debugLineNum = 223;BA.debugLine="mWorld.DestroyBody(b)";
_mworld.DestroyBody(_b);
 }
};
 //BA.debugLineNum = 225;BA.debugLine="FutureTasks.Initialize";
_futuretasks.Initialize();
 //BA.debugLineNum = 226;BA.debugLine="LastDrawingTasks.Clear";
_lastdrawingtasks.Clear();
 //BA.debugLineNum = 227;BA.debugLine="MainBC.FillRect(xui.Color_Transparent, MainBC.Tar";
_mainbc._fillrect(_xui.Color_Transparent,_mainbc._targetrect);
 //BA.debugLineNum = 228;BA.debugLine="gs.Initialize";
_gs.Initialize();
 //BA.debugLineNum = 229;BA.debugLine="gs.GameTimeMs = 0";
_gs.GameTimeMs /*int*/  = (int) (0);
 //BA.debugLineNum = 230;BA.debugLine="gs.BodiesToDelete.Initialize";
_gs.BodiesToDelete /*anywheresoftware.b4a.objects.collections.List*/ .Initialize();
 //BA.debugLineNum = 231;BA.debugLine="UpdateTimeParameters";
_updatetimeparameters();
 //BA.debugLineNum = 232;BA.debugLine="End Sub";
return "";
}
public float  _rndfloat(float _fromvalue,float _tovalue) throws Exception{
 //BA.debugLineNum = 506;BA.debugLine="Public Sub RndFloat (FromValue As Float, ToValue A";
 //BA.debugLineNum = 507;BA.debugLine="Return Rnd(FromValue * 100000, ToValue * 100000)";
if (true) return (float) (__c.Rnd((int) (_fromvalue*100000),(int) (_tovalue*100000))/(double)100000);
 //BA.debugLineNum = 508;BA.debugLine="End Sub";
return 0f;
}
public String  _runfuturetasks() throws Exception{
int _i = 0;
b4a.example.x2utils._x2futuretask _ft = null;
 //BA.debugLineNum = 399;BA.debugLine="Private Sub RunFutureTasks";
 //BA.debugLineNum = 400;BA.debugLine="For i = FutureTasks.Size - 1 To 0 Step - 1";
{
final int step1 = -1;
final int limit1 = (int) (0);
_i = (int) (_futuretasks.getSize()-1) ;
for (;_i >= limit1 ;_i = _i + step1 ) {
 //BA.debugLineNum = 401;BA.debugLine="Dim ft As X2FutureTask = FutureTasks.Get(i)";
_ft = (b4a.example.x2utils._x2futuretask)(_futuretasks.Get(_i));
 //BA.debugLineNum = 402;BA.debugLine="If gs.GameTimeMs >= ft.GameTimeMs Then";
if (_gs.GameTimeMs /*int*/ >=_ft.GameTimeMs /*int*/ ) { 
 //BA.debugLineNum = 403;BA.debugLine="FutureTasks.RemoveAt(i)";
_futuretasks.RemoveAt(_i);
 //BA.debugLineNum = 404;BA.debugLine="If ft.Disabled = False Then CallSub2(ft.Callbac";
if (_ft.Disabled /*boolean*/ ==__c.False) { 
__c.CallSubNew2(ba,_ft.Callback /*Object*/ ,_ft.SubName /*String*/ ,(Object)(_ft));};
 }else {
 //BA.debugLineNum = 406;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 //BA.debugLineNum = 409;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.B2Vec2  _screenpointtoworld(int _x,int _y) throws Exception{
float _scale = 0f;
anywheresoftware.b4a.objects.B2Vec2 _position = null;
 //BA.debugLineNum = 372;BA.debugLine="Public Sub ScreenPointToWorld (x As Int, y As Int)";
 //BA.debugLineNum = 373;BA.debugLine="Dim scale As Float = mTargetView.Width / MainBC.m";
_scale = (float) (_mtargetview.getWidth()/(double)_mainbc._mwidth*_mbcpixelspermeter);
 //BA.debugLineNum = 374;BA.debugLine="Dim position As B2Vec2";
_position = new anywheresoftware.b4a.objects.B2Vec2();
 //BA.debugLineNum = 375;BA.debugLine="position.X = x / scale + ScreenAABB.BottomLeft.X";
_position.setX((float) (_x/(double)_scale+_screenaabb.getBottomLeft().getX()));
 //BA.debugLineNum = 376;BA.debugLine="position.Y = (mTargetView.Height - 1 - y) / scale";
_position.setY((float) ((_mtargetview.getHeight()-1-_y)/(double)_scale+_screenaabb.getBottomLeft().getY()));
 //BA.debugLineNum = 377;BA.debugLine="Return position";
if (true) return _position;
 //BA.debugLineNum = 378;BA.debugLine="End Sub";
return null;
}
public String  _setbitmapwithfitorfill(anywheresoftware.b4a.objects.B4XViewWrapper _vtargetview,anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp) throws Exception{
anywheresoftware.b4a.objects.ImageViewWrapper _iv = null;
 //BA.debugLineNum = 382;BA.debugLine="Public Sub SetBitmapWithFitOrFill (vTargetView As";
 //BA.debugLineNum = 383;BA.debugLine="vTargetView.SetBitmap(bmp)";
_vtargetview.SetBitmap((android.graphics.Bitmap)(_bmp.getObject()));
 //BA.debugLineNum = 387;BA.debugLine="Dim iv As ImageView = vTargetView";
_iv = new anywheresoftware.b4a.objects.ImageViewWrapper();
_iv = (anywheresoftware.b4a.objects.ImageViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.ImageViewWrapper(), (android.widget.ImageView)(_vtargetview.getObject()));
 //BA.debugLineNum = 388;BA.debugLine="iv.Gravity = Gravity.FILL";
_iv.setGravity(__c.Gravity.FILL);
 //BA.debugLineNum = 390;BA.debugLine="End Sub";
return "";
}
public String  _start() throws Exception{
 //BA.debugLineNum = 245;BA.debugLine="Public Sub Start";
 //BA.debugLineNum = 246;BA.debugLine="If IsRunning Then Return";
if (_isrunning) { 
if (true) return "";};
 //BA.debugLineNum = 247;BA.debugLine="IsRunning = True";
_isrunning = __c.True;
 //BA.debugLineNum = 248;BA.debugLine="Drawing = False";
_drawing = __c.False;
 //BA.debugLineNum = 249;BA.debugLine="MainLoop";
_mainloop();
 //BA.debugLineNum = 250;BA.debugLine="End Sub";
return "";
}
public String  _stop() throws Exception{
 //BA.debugLineNum = 252;BA.debugLine="Public Sub Stop";
 //BA.debugLineNum = 253;BA.debugLine="ResumableIndex = ResumableIndex + 1";
_resumableindex = (int) (_resumableindex+1);
 //BA.debugLineNum = 254;BA.debugLine="IsRunning = False";
_isrunning = __c.False;
 //BA.debugLineNum = 255;BA.debugLine="End Sub";
return "";
}
public String  _updatetimeparameters() throws Exception{
 //BA.debugLineNum = 235;BA.debugLine="Public Sub UpdateTimeParameters";
 //BA.debugLineNum = 236;BA.debugLine="TimeStepMs = 1000 / TargetFPS";
_timestepms = (float) (1000/(double)_targetfps);
 //BA.debugLineNum = 237;BA.debugLine="Dim SleepTime As Int = TimeStepMs";
_sleeptime = (int) (_timestepms);
 //BA.debugLineNum = 238;BA.debugLine="If xui.IsB4A Then SleepTime = SleepTime - 2";
if (_xui.getIsB4A()) { 
_sleeptime = (int) (_sleeptime-2);};
 //BA.debugLineNum = 239;BA.debugLine="If xui.IsB4J Then SleepTime = SleepTime - 1";
if (_xui.getIsB4J()) { 
_sleeptime = (int) (_sleeptime-1);};
 //BA.debugLineNum = 240;BA.debugLine="TimeStepMs = TimeStepMs / SlowDownPhysicsScale";
_timestepms = (float) (_timestepms/(double)_slowdownphysicsscale);
 //BA.debugLineNum = 241;BA.debugLine="LoopsPerSecond = TargetFPS";
_loopspersecond = (float) (_targetfps);
 //BA.debugLineNum = 242;BA.debugLine="End Sub";
return "";
}
public String  _updateworldcenter(anywheresoftware.b4a.objects.B2Vec2 _centerpointinmeters) throws Exception{
 //BA.debugLineNum = 336;BA.debugLine="Public Sub UpdateWorldCenter (CenterPointInMeters";
 //BA.debugLineNum = 337;BA.debugLine="ScreenAABB.BottomLeft.X = CenterPointInMeters.X -";
_screenaabb.getBottomLeft().setX((float) (_centerpointinmeters.getX()-_mainbc._mwidth/(double)2/(double)_mbcpixelspermeter));
 //BA.debugLineNum = 338;BA.debugLine="ScreenAABB.BottomLeft.Y = CenterPointInMeters.Y -";
_screenaabb.getBottomLeft().setY((float) (_centerpointinmeters.getY()-_mainbc._mheight/(double)2/(double)_mbcpixelspermeter));
 //BA.debugLineNum = 339;BA.debugLine="ScreenAABB.TopRight.X = CenterPointInMeters.X + M";
_screenaabb.getTopRight().setX((float) (_centerpointinmeters.getX()+_mainbc._mwidth/(double)2/(double)_mbcpixelspermeter));
 //BA.debugLineNum = 340;BA.debugLine="ScreenAABB.TopRight.Y = CenterPointInMeters.Y + M";
_screenaabb.getTopRight().setY((float) (_centerpointinmeters.getY()+_mainbc._mheight/(double)2/(double)_mbcpixelspermeter));
 //BA.debugLineNum = 341;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.B2Vec2  _worldpointtomainbc(float _x,float _y) throws Exception{
anywheresoftware.b4a.objects.B2Vec2 _position = null;
 //BA.debugLineNum = 365;BA.debugLine="Public Sub WorldPointToMainBC (x As Float, y As Fl";
 //BA.debugLineNum = 366;BA.debugLine="Dim position As B2Vec2";
_position = new anywheresoftware.b4a.objects.B2Vec2();
 //BA.debugLineNum = 367;BA.debugLine="position.X = Round((x  - ScreenAABB.BottomLeft.X)";
_position.setX((float) (__c.Round((_x-_screenaabb.getBottomLeft().getX())*_mbcpixelspermeter)));
 //BA.debugLineNum = 368;BA.debugLine="position.Y = Round(MainBC.mHeight - 1 - (y - Scre";
_position.setY((float) (__c.Round(_mainbc._mheight-1-(_y-_screenaabb.getBottomLeft().getY())*_mbcpixelspermeter)));
 //BA.debugLineNum = 369;BA.debugLine="Return position";
if (true) return _position;
 //BA.debugLineNum = 370;BA.debugLine="End Sub";
return null;
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
if (BA.fastSubCompare(sub, "START"))
	return _start();
if (BA.fastSubCompare(sub, "STOP"))
	return _stop();
return BA.SubDelegator.SubNotFound;
}
}
