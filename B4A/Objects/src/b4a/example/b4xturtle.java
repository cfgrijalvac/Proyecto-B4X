package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class b4xturtle extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.example.b4xturtle");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.example.b4xturtle.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public String _meventname = "";
public Object _mcallback = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _mbase = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public anywheresoftware.b4a.objects.collections.List _layers = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _turtlelayer = null;
public float _mdpiscale = 0f;
public b4a.example.bitmapcreator _mturtlebc = null;
public anywheresoftware.b4a.objects.collections.List _queue = null;
public anywheresoftware.b4a.objects.Timer _maintimer = null;
public int _timerinterval = 0;
public b4a.example.b4xturtle._turtlestate _state = null;
public int _distancepersecond = 0;
public b4a.example.bcpath._bcbrush _transparentturtlelayerbrush = null;
public boolean _turtlebcisdrawing = false;
public b4a.example.bcpath._bcbrush _turtlebrush = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _panel1 = null;
public int _degreespersecond = 0;
public int _mwidth = 0;
public int _mheight = 0;
public anywheresoftware.b4a.objects.collections.List _statesstack = null;
public boolean _ready = false;
public float _bcscale = 0f;
public long _debuglasttouchevent = 0L;
public int _turtlecolor = 0;
public int _resizeindex = 0;
public Object _tag = null;
public boolean _rabbitlooprunning = false;
public b4a.example.bitmapcreator _floodbc = null;
public int _alphaleveltotreatastransparent = 0;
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
public static class _turtleaction{
public boolean IsInitialized;
public int Duration;
public float Param1;
public long StartTime;
public String RunSub;
public anywheresoftware.b4a.objects.collections.List Extra;
public void Initialize() {
IsInitialized = true;
Duration = 0;
Param1 = 0f;
StartTime = 0L;
RunSub = "";
Extra = new anywheresoftware.b4a.objects.collections.List();
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _turtlestate{
public boolean IsInitialized;
public float UserX;
public float UserY;
public float Degree;
public boolean PenDown;
public int PenColor;
public float PenThickness;
public float SpeedFactor;
public anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont Fnt;
public String Alignment;
public boolean TurtleVisible;
public boolean RabbitMode;
public int CanvasLayer;
public anywheresoftware.b4a.objects.collections.List PolygonPoints;
public boolean TrackPolygon;
public void Initialize() {
IsInitialized = true;
UserX = 0f;
UserY = 0f;
Degree = 0f;
PenDown = false;
PenColor = 0;
PenThickness = 0f;
SpeedFactor = 0f;
Fnt = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont();
Alignment = "";
TurtleVisible = false;
RabbitMode = false;
CanvasLayer = 0;
PolygonPoints = new anywheresoftware.b4a.objects.collections.List();
TrackPolygon = false;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _turtletouchargs{
public boolean IsInitialized;
public float X;
public float Y;
public boolean Up;
public boolean Down;
public boolean Move;
public void Initialize() {
IsInitialized = true;
X = 0f;
Y = 0f;
Up = false;
Down = false;
Move = false;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public String  _actionsloop() throws Exception{
int _accumulatedtime = 0;
b4a.example.b4xturtle._turtleaction _ta = null;
int _duration = 0;
float _stage = 0f;
 //BA.debugLineNum = 150;BA.debugLine="Private Sub ActionsLoop";
 //BA.debugLineNum = 151;BA.debugLine="DrawTurtle";
_drawturtle();
 //BA.debugLineNum = 152;BA.debugLine="Dim AccumulatedTime As Int";
_accumulatedtime = 0;
 //BA.debugLineNum = 153;BA.debugLine="Do While Queue.Size > 0 And MainTimer.Enabled And";
while (_queue.getSize()>0 && _maintimer.getEnabled() && _state.RabbitMode /*boolean*/ ==__c.False) {
 //BA.debugLineNum = 154;BA.debugLine="Dim ta As TurtleAction = Queue.Get(0)";
_ta = (b4a.example.b4xturtle._turtleaction)(_queue.Get((int) (0)));
 //BA.debugLineNum = 155;BA.debugLine="Dim Duration As Int = ta.Duration / State.SpeedF";
_duration = (int) (_ta.Duration /*int*/ /(double)_state.SpeedFactor /*float*/ );
 //BA.debugLineNum = 156;BA.debugLine="If Duration > 0 Then";
if (_duration>0) { 
 //BA.debugLineNum = 157;BA.debugLine="If ta.StartTime = 0 Then";
if (_ta.StartTime /*long*/ ==0) { 
 //BA.debugLineNum = 158;BA.debugLine="ta.StartTime = DateTime.Now - TimerInterval";
_ta.StartTime /*long*/  = (long) (__c.DateTime.getNow()-_timerinterval);
 //BA.debugLineNum = 159;BA.debugLine="RunAction(ta, 0)";
_runaction(_ta,(float) (0));
 };
 //BA.debugLineNum = 161;BA.debugLine="Dim Stage As Float = Max(0, Min(1, (DateTime.No";
_stage = (float) (__c.Max(0,__c.Min(1,(__c.DateTime.getNow()-_ta.StartTime /*long*/ )/(double)_duration)));
 //BA.debugLineNum = 162;BA.debugLine="RunAction(ta, Stage)";
_runaction(_ta,_stage);
 //BA.debugLineNum = 163;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 164;BA.debugLine="Queue.RemoveAt(0)";
_queue.RemoveAt((int) (0));
 //BA.debugLineNum = 165;BA.debugLine="AccumulatedTime = AccumulatedTime + Duration";
_accumulatedtime = (int) (_accumulatedtime+_duration);
 //BA.debugLineNum = 166;BA.debugLine="If AccumulatedTime > 2 * TimerInterval Then Re";
if (_accumulatedtime>2*_timerinterval) { 
if (true) return "";};
 }else {
 //BA.debugLineNum = 168;BA.debugLine="Return";
if (true) return "";
 };
 }else {
 //BA.debugLineNum = 171;BA.debugLine="RunAction(ta, 0)";
_runaction(_ta,(float) (0));
 //BA.debugLineNum = 172;BA.debugLine="RunAction(ta, 1)";
_runaction(_ta,(float) (1));
 //BA.debugLineNum = 173;BA.debugLine="Queue.RemoveAt(0)";
_queue.RemoveAt((int) (0));
 };
 }
;
 //BA.debugLineNum = 176;BA.debugLine="If State.RabbitMode = False Then";
if (_state.RabbitMode /*boolean*/ ==__c.False) { 
 //BA.debugLineNum = 177;BA.debugLine="If xui.SubExists(mCallBack, mEventName & \"_done\"";
if (_xui.SubExists(ba,_mcallback,_meventname+"_done",(int) (0))) { 
 //BA.debugLineNum = 178;BA.debugLine="CallSubDelayed(mCallBack, mEventName & \"_done\")";
__c.CallSubDelayed(ba,_mcallback,_meventname+"_done");
 };
 //BA.debugLineNum = 180;BA.debugLine="MainTimer.Enabled = False";
_maintimer.setEnabled(__c.False);
 };
 //BA.debugLineNum = 182;BA.debugLine="RefreshTurtleAfterLoop";
_refreshturtleafterloop();
 //BA.debugLineNum = 183;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _addaction(b4a.example.b4xturtle._turtleaction _ta) throws Exception{
 //BA.debugLineNum = 230;BA.debugLine="Private Sub AddAction(TA As TurtleAction) As B4XTu";
 //BA.debugLineNum = 231;BA.debugLine="Queue.Add(TA)";
_queue.Add((Object)(_ta));
 //BA.debugLineNum = 232;BA.debugLine="If State.RabbitMode Then";
if (_state.RabbitMode /*boolean*/ ) { 
 //BA.debugLineNum = 233;BA.debugLine="RabbitLoop";
_rabbitloop();
 }else {
 //BA.debugLineNum = 235;BA.debugLine="If MainTimer.Enabled = False Then";
if (_maintimer.getEnabled()==__c.False) { 
 //BA.debugLineNum = 236;BA.debugLine="MainTimer.Enabled = True";
_maintimer.setEnabled(__c.True);
 };
 };
 //BA.debugLineNum = 239;BA.debugLine="Return Me";
if (true) return (b4a.example.b4xturtle)(this);
 //BA.debugLineNum = 240;BA.debugLine="End Sub";
return null;
}
public b4a.example.b4xturtle  _arc(float _sweepangle,float _radius) throws Exception{
int _i = 0;
 //BA.debugLineNum = 918;BA.debugLine="Public Sub Arc (SweepAngle As Float, Radius As Flo";
 //BA.debugLineNum = 919;BA.debugLine="PushState";
_pushstate();
 //BA.debugLineNum = 920;BA.debugLine="RabbitMode.TurnLeft(SweepAngle / 2).PenUp.MoveFor";
_rabbitmode()._turnleft /*b4a.example.b4xturtle*/ ((float) (_sweepangle/(double)2))._penup /*b4a.example.b4xturtle*/ ()._moveforward /*b4a.example.b4xturtle*/ (_radius)._pendown /*b4a.example.b4xturtle*/ ()._turnright /*b4a.example.b4xturtle*/ ((float) (90));
 //BA.debugLineNum = 921;BA.debugLine="For i = 0 To SweepAngle";
{
final int step3 = 1;
final int limit3 = (int) (_sweepangle);
_i = (int) (0) ;
for (;_i <= limit3 ;_i = _i + step3 ) {
 //BA.debugLineNum = 922;BA.debugLine="MoveForward(2 * cPI * Radius / 360).TurnRight(1)";
_moveforward((float) (2*__c.cPI*_radius/(double)360))._turnright /*b4a.example.b4xturtle*/ ((float) (1));
 }
};
 //BA.debugLineNum = 924;BA.debugLine="PopState";
_popstate();
 //BA.debugLineNum = 925;BA.debugLine="Return Me";
if (true) return (b4a.example.b4xturtle)(this);
 //BA.debugLineNum = 926;BA.debugLine="End Sub";
return null;
}
public void  _base_resize(double _width,double _height) throws Exception{
ResumableSub_Base_Resize rsub = new ResumableSub_Base_Resize(this,_width,_height);
rsub.resume(ba, null);
}
public static class ResumableSub_Base_Resize extends BA.ResumableSub {
public ResumableSub_Base_Resize(b4a.example.b4xturtle parent,double _width,double _height) {
this.parent = parent;
this._width = _width;
this._height = _height;
}
b4a.example.b4xturtle parent;
double _width;
double _height;
int _i = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
int _myindex = 0;
anywheresoftware.b4a.objects.B4XCanvas _layer = null;
int step5;
int limit5;
anywheresoftware.b4a.BA.IterableList group15;
int index15;
int groupLen15;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 105;BA.debugLine="If Width = 0 Or Height = 0 Then Return";
if (true) break;

case 1:
//if
this.state = 6;
if (_width==0 || _height==0) { 
this.state = 3;
;}if (true) break;

case 3:
//C
this.state = 6;
if (true) return ;
if (true) break;

case 6:
//C
this.state = 7;
;
 //BA.debugLineNum = 106;BA.debugLine="mWidth = Width / mDPIScale";
parent._mwidth = (int) (_width/(double)parent._mdpiscale);
 //BA.debugLineNum = 107;BA.debugLine="mHeight = Height / mDPIScale";
parent._mheight = (int) (_height/(double)parent._mdpiscale);
 //BA.debugLineNum = 108;BA.debugLine="Log($\"B4XTurtle size: $1.0{mWidth}x$1.0{mHeight}\"";
parent.__c.LogImpl("924051716",("B4XTurtle size: "+parent.__c.SmartStringFormatter("1.0",(Object)(parent._mwidth))+"x"+parent.__c.SmartStringFormatter("1.0",(Object)(parent._mheight))+""),0);
 //BA.debugLineNum = 109;BA.debugLine="For i = 0 To mBase.NumberOfViews - 1";
if (true) break;

case 7:
//for
this.state = 10;
step5 = 1;
limit5 = (int) (parent._mbase.getNumberOfViews()-1);
_i = (int) (0) ;
this.state = 28;
if (true) break;

case 28:
//C
this.state = 10;
if ((step5 > 0 && _i <= limit5) || (step5 < 0 && _i >= limit5)) this.state = 9;
if (true) break;

case 29:
//C
this.state = 28;
_i = ((int)(0 + _i + step5)) ;
if (true) break;

case 9:
//C
this.state = 29;
 //BA.debugLineNum = 110;BA.debugLine="Dim p As B4XView = mBase.GetView(i)";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = parent._mbase.GetView(_i);
 //BA.debugLineNum = 111;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, Width, Height)";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) (_width),(int) (_height));
 if (true) break;
if (true) break;

case 10:
//C
this.state = 11;
;
 //BA.debugLineNum = 113;BA.debugLine="ResizeIndex = ResizeIndex + 1";
parent._resizeindex = (int) (parent._resizeindex+1);
 //BA.debugLineNum = 114;BA.debugLine="Dim MyIndex As Int = ResizeIndex";
_myindex = parent._resizeindex;
 //BA.debugLineNum = 115;BA.debugLine="Do While TurtleBCIsDrawing";
if (true) break;

case 11:
//do while
this.state = 14;
while (parent._turtlebcisdrawing) {
this.state = 13;
if (true) break;
}
if (true) break;

case 13:
//C
this.state = 11;
 //BA.debugLineNum = 116;BA.debugLine="Sleep(50)";
parent.__c.Sleep(ba,this,(int) (50));
this.state = 30;
return;
case 30:
//C
this.state = 11;
;
 if (true) break;
;
 //BA.debugLineNum = 118;BA.debugLine="If MyIndex <> ResizeIndex Then Return";

case 14:
//if
this.state = 19;
if (_myindex!=parent._resizeindex) { 
this.state = 16;
;}if (true) break;

case 16:
//C
this.state = 19;
if (true) return ;
if (true) break;

case 19:
//C
this.state = 20;
;
 //BA.debugLineNum = 119;BA.debugLine="For Each layer As B4XCanvas In Layers";
if (true) break;

case 20:
//for
this.state = 27;
group15 = parent._layers;
index15 = 0;
groupLen15 = group15.getSize();
this.state = 31;
if (true) break;

case 31:
//C
this.state = 27;
if (index15 < groupLen15) {
this.state = 22;
_layer = (anywheresoftware.b4a.objects.B4XCanvas)(group15.Get(index15));}
if (true) break;

case 32:
//C
this.state = 31;
index15++;
if (true) break;

case 22:
//C
this.state = 23;
 //BA.debugLineNum = 120;BA.debugLine="If xui.IsB4i Then";
if (true) break;

case 23:
//if
this.state = 26;
if (parent._xui.getIsB4i()) { 
this.state = 25;
}if (true) break;

case 25:
//C
this.state = 26;
 //BA.debugLineNum = 121;BA.debugLine="layer.ClearRect(layer.TargetRect)";
_layer.ClearRect(_layer.getTargetRect());
 //BA.debugLineNum = 122;BA.debugLine="layer.Invalidate";
_layer.Invalidate();
 if (true) break;

case 26:
//C
this.state = 32;
;
 //BA.debugLineNum = 124;BA.debugLine="layer.Resize(Width, Height)";
_layer.Resize((float) (_width),(float) (_height));
 if (true) break;
if (true) break;

case 27:
//C
this.state = -1;
;
 //BA.debugLineNum = 126;BA.debugLine="PrepareLayers";
parent._preparelayers();
 //BA.debugLineNum = 127;BA.debugLine="DrawTurtle";
parent._drawturtle();
 //BA.debugLineNum = 128;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 5;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 6;BA.debugLine="Private mEventName As String 'ignore";
_meventname = "";
 //BA.debugLineNum = 7;BA.debugLine="Private mCallBack As Object 'ignore";
_mcallback = new Object();
 //BA.debugLineNum = 8;BA.debugLine="Public mBase As B4XView 'ignore";
_mbase = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 9;BA.debugLine="Private xui As XUI 'ignore";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 10;BA.debugLine="Private Layers As List";
_layers = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 11;BA.debugLine="Public TurtleLayer As B4XView";
_turtlelayer = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 12;BA.debugLine="Private mDPIScale As Float";
_mdpiscale = 0f;
 //BA.debugLineNum = 13;BA.debugLine="Private mTurtleBC As BitmapCreator";
_mturtlebc = new b4a.example.bitmapcreator();
 //BA.debugLineNum = 14;BA.debugLine="Type TurtleAction (Duration As Int, Param1 As Flo";
;
 //BA.debugLineNum = 15;BA.debugLine="Type TurtleState (UserX As Float, UserY As Float,";
;
 //BA.debugLineNum = 18;BA.debugLine="Type TurtleTouchArgs (X As Float, Y As Float, Up";
;
 //BA.debugLineNum = 19;BA.debugLine="Private Queue As List";
_queue = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 20;BA.debugLine="Private MainTimer As Timer";
_maintimer = new anywheresoftware.b4a.objects.Timer();
 //BA.debugLineNum = 21;BA.debugLine="Private TimerInterval As Int = 16";
_timerinterval = (int) (16);
 //BA.debugLineNum = 22;BA.debugLine="Private State As TurtleState";
_state = new b4a.example.b4xturtle._turtlestate();
 //BA.debugLineNum = 23;BA.debugLine="Public DistancePerSecond As Int = 200";
_distancepersecond = (int) (200);
 //BA.debugLineNum = 24;BA.debugLine="Private TransparentTurtleLayerBrush As BCBrush";
_transparentturtlelayerbrush = new b4a.example.bcpath._bcbrush();
 //BA.debugLineNum = 25;BA.debugLine="Private TurtleBCIsDrawing As Boolean";
_turtlebcisdrawing = false;
 //BA.debugLineNum = 26;BA.debugLine="Private TurtleBrush As BCBrush";
_turtlebrush = new b4a.example.bcpath._bcbrush();
 //BA.debugLineNum = 27;BA.debugLine="Private Panel1 As B4XView";
_panel1 = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 28;BA.debugLine="Public DegreesPerSecond As Int = 720";
_degreespersecond = (int) (720);
 //BA.debugLineNum = 29;BA.debugLine="Private mWidth, mHeight As Int";
_mwidth = 0;
_mheight = 0;
 //BA.debugLineNum = 30;BA.debugLine="Private StatesStack As List";
_statesstack = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 31;BA.debugLine="Private Ready As Boolean";
_ready = false;
 //BA.debugLineNum = 32;BA.debugLine="Private bcScale As Float = xui.Scale";
_bcscale = _xui.getScale();
 //BA.debugLineNum = 33;BA.debugLine="Private DebugLastTouchEvent As Long 'ignore";
_debuglasttouchevent = 0L;
 //BA.debugLineNum = 34;BA.debugLine="Private TurtleColor As Int";
_turtlecolor = 0;
 //BA.debugLineNum = 35;BA.debugLine="Private ResizeIndex As Int";
_resizeindex = 0;
 //BA.debugLineNum = 36;BA.debugLine="Public Tag As Object";
_tag = new Object();
 //BA.debugLineNum = 37;BA.debugLine="Private RabbitLoopRunning As Boolean";
_rabbitlooprunning = false;
 //BA.debugLineNum = 38;BA.debugLine="Private FloodBC As BitmapCreator";
_floodbc = new b4a.example.bitmapcreator();
 //BA.debugLineNum = 39;BA.debugLine="Private const AlphaLevelToTreatAsTransparent As I";
_alphaleveltotreatastransparent = (int) (100);
 //BA.debugLineNum = 43;BA.debugLine="End Sub";
return "";
}
public String  _clear_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
anywheresoftware.b4a.objects.B4XCanvas _layer = null;
 //BA.debugLineNum = 356;BA.debugLine="Private Sub Clear_Action (TA As TurtleAction, Stag";
 //BA.debugLineNum = 357;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 358;BA.debugLine="Dim layer As B4XCanvas = GetLayer";
_layer = _getlayer();
 //BA.debugLineNum = 359;BA.debugLine="layer.ClearRect(layer.TargetRect)";
_layer.ClearRect(_layer.getTargetRect());
 //BA.debugLineNum = 360;BA.debugLine="RefreshMain";
_refreshmain();
 };
 //BA.debugLineNum = 362;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _clearrect(float _left,float _top,float _width,float _height) throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
anywheresoftware.b4a.objects.B4XCanvas.B4XRect _r = null;
 //BA.debugLineNum = 243;BA.debugLine="Public Sub ClearRect (Left As Float, Top As Float,";
 //BA.debugLineNum = 244;BA.debugLine="Dim ta As TurtleAction = CreateTurtleAction(0, 0,";
_ta = _createturtleaction((int) (0),(float) (0),"ClearRect_Action");
 //BA.debugLineNum = 245;BA.debugLine="Dim r As B4XRect";
_r = new anywheresoftware.b4a.objects.B4XCanvas.B4XRect();
 //BA.debugLineNum = 246;BA.debugLine="r.Initialize(UserToCanvas(Left), UserToCanvas(Top";
_r.Initialize(_usertocanvas(_left),_usertocanvas(_top),(float) (0),(float) (0));
 //BA.debugLineNum = 247;BA.debugLine="r.Width = UserToCanvas(Width)";
_r.setWidth(_usertocanvas(_width));
 //BA.debugLineNum = 248;BA.debugLine="r.Height = UserToCanvas(Height)";
_r.setHeight(_usertocanvas(_height));
 //BA.debugLineNum = 249;BA.debugLine="ta.Extra = Array(r)";
_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/  = anywheresoftware.b4a.keywords.Common.ArrayToList(new Object[]{(Object)(_r)});
 //BA.debugLineNum = 250;BA.debugLine="Return AddAction(ta)";
if (true) return _addaction(_ta);
 //BA.debugLineNum = 251;BA.debugLine="End Sub";
return null;
}
public String  _clearrect_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
 //BA.debugLineNum = 253;BA.debugLine="Private Sub ClearRect_Action (ta As TurtleAction,";
 //BA.debugLineNum = 254;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 255;BA.debugLine="GetLayer.ClearRect(ta.Extra.Get(0))";
_getlayer().ClearRect((anywheresoftware.b4a.objects.B4XCanvas.B4XRect)(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (0))));
 //BA.debugLineNum = 256;BA.debugLine="RefreshMain";
_refreshmain();
 };
 //BA.debugLineNum = 258;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _clearscreen() throws Exception{
 //BA.debugLineNum = 271;BA.debugLine="Public Sub ClearScreen As B4XTurtle";
 //BA.debugLineNum = 272;BA.debugLine="Return AddAction(CreateTurtleAction(0, 0, \"Clear_";
if (true) return _addaction(_createturtleaction((int) (0),(float) (0),"Clear_Action"));
 //BA.debugLineNum = 273;BA.debugLine="End Sub";
return null;
}
public boolean  _colorsequal(b4a.example.bitmapcreator._premultipliedcolor _pm1,b4a.example.bitmapcreator._premultipliedcolor _pm2) throws Exception{
int _a = 0;
 //BA.debugLineNum = 864;BA.debugLine="Private Sub ColorsEqual(pm1 As PremultipliedColor,";
 //BA.debugLineNum = 865;BA.debugLine="Dim a As Int = Bit.And(0xff, pm1.a)";
_a = __c.Bit.And(((int)0xff),_pm1.a);
 //BA.debugLineNum = 866;BA.debugLine="Return (a > 0 And a < AlphaLevelToTreatAsTranspar";
if (true) return (_a>0 && _a<_alphaleveltotreatastransparent) || (_pm1.a==_pm2.a && _pm1.r==_pm2.r && _pm1.g==_pm2.g && _pm1.b==_pm2.b);
 //BA.debugLineNum = 867;BA.debugLine="End Sub";
return false;
}
public String  _createcanvaslayer() throws Exception{
anywheresoftware.b4a.objects.B4XCanvas _cvs = null;
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
 //BA.debugLineNum = 84;BA.debugLine="Private Sub CreateCanvasLayer";
 //BA.debugLineNum = 85;BA.debugLine="Dim cvs As B4XCanvas";
_cvs = new anywheresoftware.b4a.objects.B4XCanvas();
 //BA.debugLineNum = 86;BA.debugLine="If Layers.Size > 0 Then";
if (_layers.getSize()>0) { 
 //BA.debugLineNum = 87;BA.debugLine="Dim p As B4XView = xui.CreatePanel(\"\")";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 88;BA.debugLine="mBase.AddView(p, 0, 0, mBase.Width, mBase.Height";
_mbase.AddView((android.view.View)(_p.getObject()),(int) (0),(int) (0),_mbase.getWidth(),_mbase.getHeight());
 //BA.debugLineNum = 89;BA.debugLine="cvs.Initialize(p)";
_cvs.Initialize(_p);
 //BA.debugLineNum = 90;BA.debugLine="TurtleLayer.BringToFront";
_turtlelayer.BringToFront();
 }else {
 //BA.debugLineNum = 99;BA.debugLine="cvs.Initialize(Panel1)";
_cvs.Initialize(_panel1);
 };
 //BA.debugLineNum = 101;BA.debugLine="Layers.Add(cvs)";
_layers.Add((Object)(_cvs));
 //BA.debugLineNum = 102;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.B4XViewWrapper  _createimageview() throws Exception{
anywheresoftware.b4a.objects.ImageViewWrapper _iv = null;
 //BA.debugLineNum = 140;BA.debugLine="Private Sub CreateImageView As B4XView";
 //BA.debugLineNum = 141;BA.debugLine="Dim iv As ImageView";
_iv = new anywheresoftware.b4a.objects.ImageViewWrapper();
 //BA.debugLineNum = 142;BA.debugLine="iv.Initialize(\"\")";
_iv.Initialize(ba,"");
 //BA.debugLineNum = 143;BA.debugLine="Return iv";
if (true) return (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_iv.getObject()));
 //BA.debugLineNum = 144;BA.debugLine="End Sub";
return null;
}
public b4a.example.b4xturtle._turtleaction  _createturtleaction(int _duration,float _param1,String _runsub) throws Exception{
b4a.example.b4xturtle._turtleaction _t1 = null;
 //BA.debugLineNum = 772;BA.debugLine="Private Sub CreateTurtleAction (Duration As Int, P";
 //BA.debugLineNum = 773;BA.debugLine="Dim t1 As TurtleAction";
_t1 = new b4a.example.b4xturtle._turtleaction();
 //BA.debugLineNum = 774;BA.debugLine="t1.Initialize";
_t1.Initialize();
 //BA.debugLineNum = 775;BA.debugLine="t1.Duration = Duration";
_t1.Duration /*int*/  = _duration;
 //BA.debugLineNum = 776;BA.debugLine="t1.Param1 = Param1";
_t1.Param1 /*float*/  = _param1;
 //BA.debugLineNum = 777;BA.debugLine="t1.RunSub = RunSub";
_t1.RunSub /*String*/  = _runsub;
 //BA.debugLineNum = 778;BA.debugLine="Return t1";
if (true) return _t1;
 //BA.debugLineNum = 779;BA.debugLine="End Sub";
return null;
}
public b4a.example.b4xturtle._turtlestate  _createturtlestate(float _userx,float _usery,float _degree,boolean _pendown1,int _pencolor,float _penthickness,float _speedfactor,anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont _fnt,String _alignment,boolean _turtlevisible,boolean _rabbitmode1,int _canvaslayer) throws Exception{
b4a.example.b4xturtle._turtlestate _t1 = null;
 //BA.debugLineNum = 752;BA.debugLine="Private Sub CreateTurtleState (UserX As Float, Use";
 //BA.debugLineNum = 755;BA.debugLine="Dim t1 As TurtleState";
_t1 = new b4a.example.b4xturtle._turtlestate();
 //BA.debugLineNum = 756;BA.debugLine="t1.Initialize";
_t1.Initialize();
 //BA.debugLineNum = 757;BA.debugLine="t1.UserX = UserX";
_t1.UserX /*float*/  = _userx;
 //BA.debugLineNum = 758;BA.debugLine="t1.UserY = UserY";
_t1.UserY /*float*/  = _usery;
 //BA.debugLineNum = 759;BA.debugLine="t1.Degree = Degree";
_t1.Degree /*float*/  = _degree;
 //BA.debugLineNum = 760;BA.debugLine="t1.PenDown = PenDown1";
_t1.PenDown /*boolean*/  = _pendown1;
 //BA.debugLineNum = 761;BA.debugLine="t1.PenColor = PenColor";
_t1.PenColor /*int*/  = _pencolor;
 //BA.debugLineNum = 762;BA.debugLine="t1.PenThickness = PenThickness";
_t1.PenThickness /*float*/  = _penthickness;
 //BA.debugLineNum = 763;BA.debugLine="t1.SpeedFactor = SpeedFactor";
_t1.SpeedFactor /*float*/  = _speedfactor;
 //BA.debugLineNum = 764;BA.debugLine="t1.Fnt = Fnt";
_t1.Fnt /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/  = _fnt;
 //BA.debugLineNum = 765;BA.debugLine="t1.Alignment = Alignment";
_t1.Alignment /*String*/  = _alignment;
 //BA.debugLineNum = 766;BA.debugLine="t1.TurtleVisible = TurtleVisible";
_t1.TurtleVisible /*boolean*/  = _turtlevisible;
 //BA.debugLineNum = 767;BA.debugLine="t1.RabbitMode = RabbitMode1";
_t1.RabbitMode /*boolean*/  = _rabbitmode1;
 //BA.debugLineNum = 768;BA.debugLine="t1.CanvasLayer = CanvasLayer";
_t1.CanvasLayer /*int*/  = _canvaslayer;
 //BA.debugLineNum = 769;BA.debugLine="Return t1";
if (true) return _t1;
 //BA.debugLineNum = 770;BA.debugLine="End Sub";
return null;
}
public b4a.example.b4xturtle._turtletouchargs  _createturtletouchargs(float _x,float _y,boolean _up,boolean _down,boolean _move) throws Exception{
b4a.example.b4xturtle._turtletouchargs _t1 = null;
 //BA.debugLineNum = 801;BA.debugLine="Private Sub CreateTurtleTouchArgs (X As Float, Y A";
 //BA.debugLineNum = 802;BA.debugLine="Dim t1 As TurtleTouchArgs";
_t1 = new b4a.example.b4xturtle._turtletouchargs();
 //BA.debugLineNum = 803;BA.debugLine="t1.Initialize";
_t1.Initialize();
 //BA.debugLineNum = 804;BA.debugLine="t1.X = X";
_t1.X /*float*/  = _x;
 //BA.debugLineNum = 805;BA.debugLine="t1.Y = Y";
_t1.Y /*float*/  = _y;
 //BA.debugLineNum = 806;BA.debugLine="t1.Up = Up";
_t1.Up /*boolean*/  = _up;
 //BA.debugLineNum = 807;BA.debugLine="t1.Down = Down";
_t1.Down /*boolean*/  = _down;
 //BA.debugLineNum = 808;BA.debugLine="t1.Move = Move";
_t1.Move /*boolean*/  = _move;
 //BA.debugLineNum = 809;BA.debugLine="Return t1";
if (true) return _t1;
 //BA.debugLineNum = 810;BA.debugLine="End Sub";
return null;
}
public void  _designercreateview(Object _base,anywheresoftware.b4a.objects.LabelWrapper _lbl,anywheresoftware.b4a.objects.collections.Map _props) throws Exception{
ResumableSub_DesignerCreateView rsub = new ResumableSub_DesignerCreateView(this,_base,_lbl,_props);
rsub.resume(ba, null);
}
public static class ResumableSub_DesignerCreateView extends BA.ResumableSub {
public ResumableSub_DesignerCreateView(b4a.example.b4xturtle parent,Object _base,anywheresoftware.b4a.objects.LabelWrapper _lbl,anywheresoftware.b4a.objects.collections.Map _props) {
this.parent = parent;
this._base = _base;
this._lbl = _lbl;
this._props = _props;
}
b4a.example.b4xturtle parent;
Object _base;
anywheresoftware.b4a.objects.LabelWrapper _lbl;
anywheresoftware.b4a.objects.collections.Map _props;
String _paneleventname = "";

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 61;BA.debugLine="mBase = Base";
parent._mbase = (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_base));
 //BA.debugLineNum = 62;BA.debugLine="Tag = mBase.Tag : mBase.Tag = Me";
parent._tag = parent._mbase.getTag();
 //BA.debugLineNum = 62;BA.debugLine="Tag = mBase.Tag : mBase.Tag = Me";
parent._mbase.setTag(parent);
 //BA.debugLineNum = 63;BA.debugLine="TurtleColor = xui.PaintOrColorToColor(Props.Get(\"";
parent._turtlecolor = parent._xui.PaintOrColorToColor(_props.Get((Object)("TurtleColor")));
 //BA.debugLineNum = 64;BA.debugLine="Dim PanelEventName As String";
_paneleventname = "";
 //BA.debugLineNum = 65;BA.debugLine="If xui.SubExists(mCallBack, mEventName & \"_Touch\"";
if (true) break;

case 1:
//if
this.state = 8;
if (parent._xui.SubExists(ba,parent._mcallback,parent._meventname+"_Touch",(int) (1))) { 
this.state = 3;
;}
else {
this.state = 5;
;}if (true) break;

case 3:
//C
this.state = 8;
_paneleventname = "Panel1";
if (true) break;

case 5:
//C
this.state = 8;
_paneleventname = "";
if (true) break;

case 8:
//C
this.state = 9;
;
 //BA.debugLineNum = 66;BA.debugLine="Panel1 = xui.CreatePanel(PanelEventName)";
parent._panel1 = parent._xui.CreatePanel(ba,_paneleventname);
 //BA.debugLineNum = 67;BA.debugLine="mBase.AddView(Panel1, 0, 0, mBase.Width, mBase.He";
parent._mbase.AddView((android.view.View)(parent._panel1.getObject()),(int) (0),(int) (0),parent._mbase.getWidth(),parent._mbase.getHeight());
 //BA.debugLineNum = 68;BA.debugLine="CreateCanvasLayer";
parent._createcanvaslayer();
 //BA.debugLineNum = 69;BA.debugLine="TurtleLayer = CreateImageView";
parent._turtlelayer = parent._createimageview();
 //BA.debugLineNum = 70;BA.debugLine="mBase.AddView(TurtleLayer, 0, 0, 2dip, 2dip)";
parent._mbase.AddView((android.view.View)(parent._turtlelayer.getObject()),(int) (0),(int) (0),parent.__c.DipToCurrent((int) (2)),parent.__c.DipToCurrent((int) (2)));
 //BA.debugLineNum = 71;BA.debugLine="mDPIScale = xui.Scale";
parent._mdpiscale = parent._xui.getScale();
 //BA.debugLineNum = 72;BA.debugLine="If (xui.IsB4A) Then Base_Resize(mBase.Width, mBas";
if (true) break;

case 9:
//if
this.state = 14;
if ((parent._xui.getIsB4A())) { 
this.state = 11;
;}if (true) break;

case 11:
//C
this.state = 14;
parent._base_resize(parent._mbase.getWidth(),parent._mbase.getHeight());
if (true) break;

case 14:
//C
this.state = 15;
;
 //BA.debugLineNum = 73;BA.debugLine="If xui.IsB4i Then";
if (true) break;

case 15:
//if
this.state = 20;
if (parent._xui.getIsB4i()) { 
this.state = 17;
}else {
this.state = 19;
}if (true) break;

case 17:
//C
this.state = 20;
 //BA.debugLineNum = 74;BA.debugLine="Sleep(300)";
parent.__c.Sleep(ba,this,(int) (300));
this.state = 21;
return;
case 21:
//C
this.state = 20;
;
 if (true) break;

case 19:
//C
this.state = 20;
 //BA.debugLineNum = 76;BA.debugLine="Sleep(20)";
parent.__c.Sleep(ba,this,(int) (20));
this.state = 22;
return;
case 22:
//C
this.state = 20;
;
 if (true) break;

case 20:
//C
this.state = -1;
;
 //BA.debugLineNum = 78;BA.debugLine="Ready = True";
parent._ready = parent.__c.True;
 //BA.debugLineNum = 79;BA.debugLine="Home_Action(Null, 1)";
parent._home_action((b4a.example.b4xturtle._turtleaction)(parent.__c.Null),(float) (1));
 //BA.debugLineNum = 80;BA.debugLine="MainTimer.Enabled = True";
parent._maintimer.setEnabled(parent.__c.True);
 //BA.debugLineNum = 81;BA.debugLine="CallSub(mCallBack, mEventName & \"_Start\")";
parent.__c.CallSubNew(ba,parent._mcallback,parent._meventname+"_Start");
 //BA.debugLineNum = 82;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public b4a.example.b4xturtle  _drawbitmap(anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp) throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
 //BA.debugLineNum = 283;BA.debugLine="Public Sub DrawBitmap (Bmp As B4XBitmap) As B4XTur";
 //BA.debugLineNum = 284;BA.debugLine="Dim ta As TurtleAction = CreateTurtleAction(0, 0,";
_ta = _createturtleaction((int) (0),(float) (0),"DrawBitmap_Action");
 //BA.debugLineNum = 285;BA.debugLine="ta.Extra = Array(Bmp)";
_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/  = anywheresoftware.b4a.keywords.Common.ArrayToList(new Object[]{(Object)(_bmp.getObject())});
 //BA.debugLineNum = 286;BA.debugLine="Return AddAction(ta)";
if (true) return _addaction(_ta);
 //BA.debugLineNum = 287;BA.debugLine="End Sub";
return null;
}
public String  _drawbitmap_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
anywheresoftware.b4a.objects.B4XCanvas _cvs = null;
anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp = null;
anywheresoftware.b4a.objects.B4XCanvas.B4XRect _dest = null;
float _width = 0f;
float _height = 0f;
 //BA.debugLineNum = 289;BA.debugLine="Private Sub DrawBitmap_Action (ta As TurtleAction,";
 //BA.debugLineNum = 290;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 291;BA.debugLine="Dim cvs As B4XCanvas = GetLayer";
_cvs = _getlayer();
 //BA.debugLineNum = 292;BA.debugLine="Dim bmp As B4XBitmap = ta.Extra.Get(0)";
_bmp = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
_bmp = (anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper(), (android.graphics.Bitmap)(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (0))));
 //BA.debugLineNum = 293;BA.debugLine="Dim dest As B4XRect";
_dest = new anywheresoftware.b4a.objects.B4XCanvas.B4XRect();
 //BA.debugLineNum = 294;BA.debugLine="Dim width As Float = bmp.Width";
_width = (float) (_bmp.getWidth());
 //BA.debugLineNum = 295;BA.debugLine="Dim height As Float = bmp.Height";
_height = (float) (_bmp.getHeight());
 //BA.debugLineNum = 296;BA.debugLine="dest.Initialize(UserToCanvas(State.UserX - width";
_dest.Initialize(_usertocanvas((float) (_state.UserX /*float*/ -_width/(double)2)),_usertocanvas((float) (_state.UserY /*float*/ -_height/(double)2)),(float) (0),(float) (0));
 //BA.debugLineNum = 297;BA.debugLine="dest.Width = UserToCanvas(width)";
_dest.setWidth(_usertocanvas(_width));
 //BA.debugLineNum = 298;BA.debugLine="dest.Height = UserToCanvas(height)";
_dest.setHeight(_usertocanvas(_height));
 //BA.debugLineNum = 299;BA.debugLine="cvs.DrawBitmapRotated(bmp, dest, State.Degree)";
_cvs.DrawBitmapRotated((android.graphics.Bitmap)(_bmp.getObject()),_dest,_state.Degree /*float*/ );
 //BA.debugLineNum = 300;BA.debugLine="RefreshMain";
_refreshmain();
 };
 //BA.debugLineNum = 302;BA.debugLine="End Sub";
return "";
}
public String  _drawpolygon(anywheresoftware.b4a.objects.B4XCanvas _cvs1,anywheresoftware.b4a.objects.collections.List _points,int _color,boolean _filled,double _strokewidth) throws Exception{
float[] _firstpoint = null;
anywheresoftware.b4a.objects.B4XCanvas.B4XPath _p = null;
int _i = 0;
float[] _point = null;
 //BA.debugLineNum = 928;BA.debugLine="Private Sub DrawPolygon (cvs1 As B4XCanvas, Points";
 //BA.debugLineNum = 929;BA.debugLine="If Points.Size < 1 Then Return";
if (_points.getSize()<1) { 
if (true) return "";};
 //BA.debugLineNum = 931;BA.debugLine="Dim FirstPoint() As Float = Points.Get(0)";
_firstpoint = (float[])(_points.Get((int) (0)));
 //BA.debugLineNum = 932;BA.debugLine="Dim p As B4XPath";
_p = new anywheresoftware.b4a.objects.B4XCanvas.B4XPath();
 //BA.debugLineNum = 933;BA.debugLine="p.Initialize(FirstPoint(0), FirstPoint(1))";
_p.Initialize(_firstpoint[(int) (0)],_firstpoint[(int) (1)]);
 //BA.debugLineNum = 934;BA.debugLine="For i = 1 To Points.Size - 1";
{
final int step5 = 1;
final int limit5 = (int) (_points.getSize()-1);
_i = (int) (1) ;
for (;_i <= limit5 ;_i = _i + step5 ) {
 //BA.debugLineNum = 935;BA.debugLine="Dim point() As Float = Points.Get(i)";
_point = (float[])(_points.Get(_i));
 //BA.debugLineNum = 936;BA.debugLine="p.LineTo(point(0), point(1))";
_p.LineTo(_point[(int) (0)],_point[(int) (1)]);
 }
};
 //BA.debugLineNum = 938;BA.debugLine="cvs1.DrawPath(p, Color, Filled, StrokeWidth)";
_cvs1.DrawPath(_p,_color,_filled,(float) (_strokewidth));
 //BA.debugLineNum = 960;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _drawtext(String _text) throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
 //BA.debugLineNum = 587;BA.debugLine="Public Sub DrawText (Text As String) As B4XTurtle";
 //BA.debugLineNum = 588;BA.debugLine="Dim ta As TurtleAction = CreateTurtleAction(0, 0,";
_ta = _createturtleaction((int) (0),(float) (0),"DrawText_Action");
 //BA.debugLineNum = 589;BA.debugLine="ta.Extra = Array(Text)";
_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/  = anywheresoftware.b4a.keywords.Common.ArrayToList(new Object[]{(Object)(_text)});
 //BA.debugLineNum = 590;BA.debugLine="Return AddAction(ta)";
if (true) return _addaction(_ta);
 //BA.debugLineNum = 591;BA.debugLine="End Sub";
return null;
}
public String  _drawtext_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
String _text = "";
anywheresoftware.b4a.objects.B4XCanvas _layer = null;
anywheresoftware.b4a.objects.B4XCanvas.B4XRect _r = null;
int _baseline = 0;
 //BA.debugLineNum = 593;BA.debugLine="Private Sub DrawText_Action (TA As TurtleAction, S";
 //BA.debugLineNum = 594;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 595;BA.debugLine="Dim text As String = TA.Extra.Get(0)";
_text = BA.ObjectToString(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (0)));
 //BA.debugLineNum = 596;BA.debugLine="Dim layer As B4XCanvas = GetLayer";
_layer = _getlayer();
 //BA.debugLineNum = 597;BA.debugLine="Dim r As B4XRect = layer.MeasureText(text, State";
_r = _layer.MeasureText(_text,_state.Fnt /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/ );
 //BA.debugLineNum = 598;BA.debugLine="Dim BaseLine As Int = UserToCanvas(State.UserY)";
_baseline = (int) (_usertocanvas(_state.UserY /*float*/ )-_r.getHeight()/(double)2-_r.getTop());
 //BA.debugLineNum = 599;BA.debugLine="layer.DrawText(text, UserToCanvas(State.UserX),";
_layer.DrawText(ba,_text,_usertocanvas(_state.UserX /*float*/ ),(float) (_baseline),_state.Fnt /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/ ,_state.PenColor /*int*/ ,BA.getEnumFromString(android.graphics.Paint.Align.class,_state.Alignment /*String*/ ));
 //BA.debugLineNum = 600;BA.debugLine="RefreshMain";
_refreshmain();
 };
 //BA.debugLineNum = 602;BA.debugLine="End Sub";
return "";
}
public void  _drawturtle() throws Exception{
ResumableSub_DrawTurtle rsub = new ResumableSub_DrawTurtle(this);
rsub.resume(ba, null);
}
public static class ResumableSub_DrawTurtle extends BA.ResumableSub {
public ResumableSub_DrawTurtle(b4a.example.b4xturtle parent) {
this.parent = parent;
}
b4a.example.b4xturtle parent;
anywheresoftware.b4a.objects.collections.List _tasks = null;
int _h = 0;
int _t = 0;
float _p1x = 0f;
float _p1y = 0f;
float _p2x = 0f;
float _p2y = 0f;
float _p3x = 0f;
float _p3y = 0f;
anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 711;BA.debugLine="If State.TurtleVisible = False Then Return";
if (true) break;

case 1:
//if
this.state = 6;
if (parent._state.TurtleVisible /*boolean*/ ==parent.__c.False) { 
this.state = 3;
;}if (true) break;

case 3:
//C
this.state = 6;
if (true) return ;
if (true) break;

case 6:
//C
this.state = 7;
;
 //BA.debugLineNum = 712;BA.debugLine="If TurtleBCIsDrawing Then";
if (true) break;

case 7:
//if
this.state = 10;
if (parent._turtlebcisdrawing) { 
this.state = 9;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 714;BA.debugLine="Return";
if (true) return ;
 if (true) break;
;
 //BA.debugLineNum = 716;BA.debugLine="If mTurtleBC.IsInitialized = False Then Return";

case 10:
//if
this.state = 15;
if (parent._mturtlebc.IsInitialized()==parent.__c.False) { 
this.state = 12;
;}if (true) break;

case 12:
//C
this.state = 15;
if (true) return ;
if (true) break;

case 15:
//C
this.state = 16;
;
 //BA.debugLineNum = 717;BA.debugLine="TurtleBCIsDrawing = True";
parent._turtlebcisdrawing = parent.__c.True;
 //BA.debugLineNum = 718;BA.debugLine="Dim tasks As List";
_tasks = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 719;BA.debugLine="tasks.Initialize";
_tasks.Initialize();
 //BA.debugLineNum = 720;BA.debugLine="tasks.Add(mTurtleBC.AsyncDrawRect(mTurtleBC.Targe";
_tasks.Add((Object)(parent._mturtlebc._asyncdrawrect(parent._mturtlebc._targetrect,parent._transparentturtlelayerbrush,parent.__c.True,(int) (0))));
 //BA.debugLineNum = 721;BA.debugLine="Dim h As Int = 12";
_h = (int) (12);
 //BA.debugLineNum = 722;BA.debugLine="Dim t As Int = 15";
_t = (int) (15);
 //BA.debugLineNum = 723;BA.debugLine="Dim p1x As Float = State.UserX - h * CosD(60 + St";
_p1x = (float) (parent._state.UserX /*float*/ -_h*parent.__c.CosD(60+parent._state.Degree /*float*/ ));
 //BA.debugLineNum = 724;BA.debugLine="Dim p1y As Float = State.UserY - h * SinD(60 + St";
_p1y = (float) (parent._state.UserY /*float*/ -_h*parent.__c.SinD(60+parent._state.Degree /*float*/ ));
 //BA.debugLineNum = 725;BA.debugLine="Dim p2x As Float = State.UserX - h * SinD(30 + St";
_p2x = (float) (parent._state.UserX /*float*/ -_h*parent.__c.SinD(30+parent._state.Degree /*float*/ ));
 //BA.debugLineNum = 726;BA.debugLine="Dim p2y As Float = State.UserY + h * CosD(30 + St";
_p2y = (float) (parent._state.UserY /*float*/ +_h*parent.__c.CosD(30+parent._state.Degree /*float*/ ));
 //BA.debugLineNum = 727;BA.debugLine="Dim p3x As Float = State.UserX + t * CosD(State.D";
_p3x = (float) (parent._state.UserX /*float*/ +_t*parent.__c.CosD(parent._state.Degree /*float*/ ));
 //BA.debugLineNum = 728;BA.debugLine="Dim p3y As Float = State.UserY + t * SinD(State.D";
_p3y = (float) (parent._state.UserY /*float*/ +_t*parent.__c.SinD(parent._state.Degree /*float*/ ));
 //BA.debugLineNum = 734;BA.debugLine="tasks.Add(mTurtleBC.AsyncDrawLine(p2x * bcScale,";
_tasks.Add((Object)(parent._mturtlebc._asyncdrawline((float) (_p2x*parent._bcscale),(float) (_p2y*parent._bcscale),(float) (_p1x*parent._bcscale),(float) (_p1y*parent._bcscale),parent._turtlebrush,(int) (2*parent._bcscale))));
 //BA.debugLineNum = 735;BA.debugLine="tasks.Add(mTurtleBC.AsyncDrawLine(p2x * bcScale,";
_tasks.Add((Object)(parent._mturtlebc._asyncdrawline((float) (_p2x*parent._bcscale),(float) (_p2y*parent._bcscale),(float) (_p3x*parent._bcscale),(float) (_p3y*parent._bcscale),parent._turtlebrush,(int) (2*parent._bcscale))));
 //BA.debugLineNum = 736;BA.debugLine="tasks.Add(mTurtleBC.AsyncDrawLine(p3x * bcScale,";
_tasks.Add((Object)(parent._mturtlebc._asyncdrawline((float) (_p3x*parent._bcscale),(float) (_p3y*parent._bcscale),(float) (_p1x*parent._bcscale),(float) (_p1y*parent._bcscale),parent._turtlebrush,(int) (2*parent._bcscale))));
 //BA.debugLineNum = 738;BA.debugLine="mTurtleBC.DrawBitmapCreatorsAsync(Me, \"TurtleBC\",";
parent._mturtlebc._drawbitmapcreatorsasync(parent,"TurtleBC",_tasks);
 //BA.debugLineNum = 739;BA.debugLine="Wait For TurtleBC_BitmapReady (bmp As B4XBitmap)";
parent.__c.WaitFor("turtlebc_bitmapready", ba, this, null);
this.state = 20;
return;
case 20:
//C
this.state = 16;
_bmp = (anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper) result[0];
;
 //BA.debugLineNum = 740;BA.debugLine="If xui.IsB4J Then";
if (true) break;

case 16:
//if
this.state = 19;
if (parent._xui.getIsB4J()) { 
this.state = 18;
}if (true) break;

case 18:
//C
this.state = 19;
 //BA.debugLineNum = 741;BA.debugLine="bmp = mTurtleBC.Bitmap";
_bmp = parent._mturtlebc._getbitmap();
 if (true) break;

case 19:
//C
this.state = -1;
;
 //BA.debugLineNum = 743;BA.debugLine="mTurtleBC.SetBitmapToImageView(bmp, TurtleLayer)";
parent._mturtlebc._setbitmaptoimageview(_bmp,parent._turtlelayer);
 //BA.debugLineNum = 744;BA.debugLine="TurtleBCIsDrawing = False";
parent._turtlebcisdrawing = parent.__c.False;
 //BA.debugLineNum = 745;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _turtlebc_bitmapready(anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp) throws Exception{
}
public b4a.example.b4xturtle  _fill() throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
 //BA.debugLineNum = 870;BA.debugLine="Public Sub Fill As B4XTurtle";
 //BA.debugLineNum = 871;BA.debugLine="Dim ta As TurtleAction = CreateTurtleAction(0, 0,";
_ta = _createturtleaction((int) (0),(float) (0),"Fill_Action");
 //BA.debugLineNum = 872;BA.debugLine="Return AddAction(ta)";
if (true) return _addaction(_ta);
 //BA.debugLineNum = 873;BA.debugLine="End Sub";
return null;
}
public String  _fill_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
 //BA.debugLineNum = 875;BA.debugLine="Private Sub Fill_Action (TA As TurtleAction, Stage";
 //BA.debugLineNum = 876;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 877;BA.debugLine="FloodFill (State.UserX, State.UserY, State.PenCo";
_floodfill((int) (_state.UserX /*float*/ ),(int) (_state.UserY /*float*/ ),_state.PenColor /*int*/ );
 };
 //BA.debugLineNum = 879;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _fillpolygon() throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
 //BA.debugLineNum = 897;BA.debugLine="Public Sub FillPolygon As B4XTurtle";
 //BA.debugLineNum = 898;BA.debugLine="Dim ta As TurtleAction = CreateTurtleAction(0, 0,";
_ta = _createturtleaction((int) (0),(float) (0),"FillPolygon_Action");
 //BA.debugLineNum = 899;BA.debugLine="Return AddAction(ta)";
if (true) return _addaction(_ta);
 //BA.debugLineNum = 900;BA.debugLine="End Sub";
return null;
}
public String  _fillpolygon_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
 //BA.debugLineNum = 902;BA.debugLine="Private Sub FillPolygon_Action (TA As TurtleAction";
 //BA.debugLineNum = 903;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 904;BA.debugLine="State.TrackPolygon = False";
_state.TrackPolygon /*boolean*/  = __c.False;
 //BA.debugLineNum = 905;BA.debugLine="DrawPolygon(GetLayer, State.PolygonPoints, State";
_drawpolygon(_getlayer(),_state.PolygonPoints /*anywheresoftware.b4a.objects.collections.List*/ ,_state.PenColor /*int*/ ,__c.True,0);
 //BA.debugLineNum = 906;BA.debugLine="RefreshMain";
_refreshmain();
 //BA.debugLineNum = 907;BA.debugLine="State.PolygonPoints.Clear";
_state.PolygonPoints /*anywheresoftware.b4a.objects.collections.List*/ .Clear();
 };
 //BA.debugLineNum = 909;BA.debugLine="End Sub";
return "";
}
public String  _floodfill(int _x,int _y,int _replacementcolor) throws Exception{
anywheresoftware.b4a.objects.B4XCanvas _layer = null;
anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp = null;
anywheresoftware.b4a.objects.collections.List _xx = null;
anywheresoftware.b4a.objects.collections.List _yy = null;
b4a.example.bitmapcreator._premultipliedcolor _tpm = null;
b4a.example.bitmapcreator._premultipliedcolor _rpm = null;
b4a.example.bitmapcreator._argbcolor _argb = null;
byte _r = (byte)0;
byte _g = (byte)0;
byte _b = (byte)0;
byte _a = (byte)0;
int _nx = 0;
int _ny = 0;
 //BA.debugLineNum = 812;BA.debugLine="Private Sub FloodFill (X As Int, Y As Int, Replace";
 //BA.debugLineNum = 814;BA.debugLine="If FloodBC.IsInitialized = False Or FloodBC.mWidt";
if (_floodbc.IsInitialized()==__c.False || _floodbc._mwidth!=_mwidth || _floodbc._mheight!=_mheight) { 
 //BA.debugLineNum = 815;BA.debugLine="FloodBC.Initialize(mWidth, mHeight)";
_floodbc._initialize(ba,_mwidth,_mheight);
 };
 //BA.debugLineNum = 817;BA.debugLine="Dim layer As B4XCanvas = GetLayer";
_layer = _getlayer();
 //BA.debugLineNum = 818;BA.debugLine="Dim bmp As B4XBitmap = layer.CreateBitmap";
_bmp = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
_bmp = _layer.CreateBitmap();
 //BA.debugLineNum = 819;BA.debugLine="FloodBC.CopyPixelsFromBitmap(bmp)";
_floodbc._copypixelsfrombitmap(_bmp);
 //BA.debugLineNum = 820;BA.debugLine="Dim xx As List";
_xx = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 821;BA.debugLine="xx.Initialize";
_xx.Initialize();
 //BA.debugLineNum = 822;BA.debugLine="Dim yy As List";
_yy = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 823;BA.debugLine="yy.Initialize";
_yy.Initialize();
 //BA.debugLineNum = 824;BA.debugLine="Dim tpm, rpm As PremultipliedColor";
_tpm = new b4a.example.bitmapcreator._premultipliedcolor();
_rpm = new b4a.example.bitmapcreator._premultipliedcolor();
 //BA.debugLineNum = 825;BA.debugLine="Dim argb As ARGBColor";
_argb = new b4a.example.bitmapcreator._argbcolor();
 //BA.debugLineNum = 826;BA.debugLine="FloodBC.GetPremultipliedColor(X, Y, tpm)";
_floodbc._getpremultipliedcolor(_x,_y,_tpm);
 //BA.debugLineNum = 827;BA.debugLine="FloodBC.ARGBToPremultipliedColor(FloodBC.ColorToA";
_floodbc._argbtopremultipliedcolor(_floodbc._colortoargb(_replacementcolor,_argb),_rpm);
 //BA.debugLineNum = 828;BA.debugLine="Dim r = rpm.r, g = rpm.g, b = rpm.b, a = rpm.a As";
_r = (byte) (_rpm.r);
_g = (byte) (_rpm.g);
_b = (byte) (_rpm.b);
_a = (byte) (_rpm.a);
 //BA.debugLineNum = 829;BA.debugLine="rpm.r = r";
_rpm.r = (int) (_r);
 //BA.debugLineNum = 830;BA.debugLine="rpm.g = g";
_rpm.g = (int) (_g);
 //BA.debugLineNum = 831;BA.debugLine="rpm.b = b";
_rpm.b = (int) (_b);
 //BA.debugLineNum = 832;BA.debugLine="rpm.a = a";
_rpm.a = (int) (_a);
 //BA.debugLineNum = 833;BA.debugLine="If ColorsEqual(rpm, tpm) Then Return";
if (_colorsequal(_rpm,_tpm)) { 
if (true) return "";};
 //BA.debugLineNum = 834;BA.debugLine="SetAndAddToQueue(X, Y, xx, yy, tpm, rpm)";
_setandaddtoqueue(_x,_y,_xx,_yy,_tpm,_rpm);
 //BA.debugLineNum = 835;BA.debugLine="Do While xx.Size > 0";
while (_xx.getSize()>0) {
 //BA.debugLineNum = 836;BA.debugLine="Dim nx As Int = xx.Get(0)";
_nx = (int)(BA.ObjectToNumber(_xx.Get((int) (0))));
 //BA.debugLineNum = 837;BA.debugLine="Dim ny As Int = yy.Get(0)";
_ny = (int)(BA.ObjectToNumber(_yy.Get((int) (0))));
 //BA.debugLineNum = 838;BA.debugLine="xx.RemoveAt(0)";
_xx.RemoveAt((int) (0));
 //BA.debugLineNum = 839;BA.debugLine="yy.RemoveAt(0)";
_yy.RemoveAt((int) (0));
 //BA.debugLineNum = 840;BA.debugLine="SetAndAddToQueue(nx, ny + 1, xx, yy, tpm, rpm)";
_setandaddtoqueue(_nx,(int) (_ny+1),_xx,_yy,_tpm,_rpm);
 //BA.debugLineNum = 841;BA.debugLine="SetAndAddToQueue(nx, ny - 1, xx, yy, tpm, rpm)";
_setandaddtoqueue(_nx,(int) (_ny-1),_xx,_yy,_tpm,_rpm);
 //BA.debugLineNum = 842;BA.debugLine="SetAndAddToQueue(nx + 1, ny, xx, yy, tpm, rpm)";
_setandaddtoqueue((int) (_nx+1),_ny,_xx,_yy,_tpm,_rpm);
 //BA.debugLineNum = 843;BA.debugLine="SetAndAddToQueue(nx - 1, ny, xx, yy, tpm, rpm)";
_setandaddtoqueue((int) (_nx-1),_ny,_xx,_yy,_tpm,_rpm);
 }
;
 //BA.debugLineNum = 845;BA.debugLine="layer.ClearRect(layer.TargetRect)";
_layer.ClearRect(_layer.getTargetRect());
 //BA.debugLineNum = 846;BA.debugLine="layer.DrawBitmap(FloodBC.Bitmap, layer.TargetRect";
_layer.DrawBitmap((android.graphics.Bitmap)(_floodbc._getbitmap().getObject()),_layer.getTargetRect());
 //BA.debugLineNum = 847;BA.debugLine="layer.Invalidate";
_layer.Invalidate();
 //BA.debugLineNum = 848;BA.debugLine="End Sub";
return "";
}
public String  _forward_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
float _destx = 0f;
float _desty = 0f;
boolean _newactionsadded = false;
float _f = 0f;
float _f2 = 0f;
int _i = 0;
b4a.example.b4xturtle._turtleaction _t = null;
float _startx = 0f;
float _starty = 0f;
float _stagefixed = 0f;
float _x = 0f;
float _y = 0f;
 //BA.debugLineNum = 378;BA.debugLine="Private Sub Forward_Action (TA As TurtleAction, St";
 //BA.debugLineNum = 379;BA.debugLine="If Stage = 0 Then";
if (_stage==0) { 
 //BA.debugLineNum = 380;BA.debugLine="TA.Extra = Array(State.UserX, State.UserY)";
_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/  = anywheresoftware.b4a.keywords.Common.ArrayToList(new Object[]{(Object)(_state.UserX /*float*/ ),(Object)(_state.UserY /*float*/ )});
 //BA.debugLineNum = 381;BA.debugLine="Dim DestX As Float = State.UserX + CosD(State.De";
_destx = (float) (_state.UserX /*float*/ +__c.CosD(_state.Degree /*float*/ )*_ta.Param1 /*float*/ );
 //BA.debugLineNum = 382;BA.debugLine="Dim DestY As Float = State.UserY + SinD(State.De";
_desty = (float) (_state.UserY /*float*/ +__c.SinD(_state.Degree /*float*/ )*_ta.Param1 /*float*/ );
 //BA.debugLineNum = 383;BA.debugLine="Dim NewActionsAdded As Boolean";
_newactionsadded = false;
 //BA.debugLineNum = 384;BA.debugLine="Dim f As Float";
_f = 0f;
 //BA.debugLineNum = 385;BA.debugLine="If DestX >= mWidth Then";
if (_destx>=_mwidth) { 
 //BA.debugLineNum = 386;BA.debugLine="f = 1 - (DestX - mWidth) / (DestX - State.UserX";
_f = (float) (1-(_destx-_mwidth)/(double)(_destx-_state.UserX /*float*/ ));
 //BA.debugLineNum = 387;BA.debugLine="SetPosition(0, -1)";
_setposition((float) (0),(float) (-1));
 //BA.debugLineNum = 388;BA.debugLine="NewActionsAdded = True";
_newactionsadded = __c.True;
 }else if(_destx<0) { 
 //BA.debugLineNum = 390;BA.debugLine="f = 1 - (-DestX) / (State.UserX - DestX)";
_f = (float) (1-(-_destx)/(double)(_state.UserX /*float*/ -_destx));
 //BA.debugLineNum = 391;BA.debugLine="SetPosition(mWidth, -1)";
_setposition((float) (_mwidth),(float) (-1));
 //BA.debugLineNum = 392;BA.debugLine="NewActionsAdded = True";
_newactionsadded = __c.True;
 };
 //BA.debugLineNum = 394;BA.debugLine="If DestY >= mHeight Then";
if (_desty>=_mheight) { 
 //BA.debugLineNum = 395;BA.debugLine="Dim f2 As Float = 1 - (DestY - mHeight) / (Dest";
_f2 = (float) (1-(_desty-_mheight)/(double)(_desty-_state.UserY /*float*/ ));
 //BA.debugLineNum = 396;BA.debugLine="If NewActionsAdded And f2 < f Then";
if (_newactionsadded && _f2<_f) { 
 //BA.debugLineNum = 397;BA.debugLine="f = f2";
_f = _f2;
 //BA.debugLineNum = 398;BA.debugLine="Queue.RemoveAt(Queue.Size - 1)";
_queue.RemoveAt((int) (_queue.getSize()-1));
 //BA.debugLineNum = 399;BA.debugLine="SetPosition(-1, 0)";
_setposition((float) (-1),(float) (0));
 //BA.debugLineNum = 400;BA.debugLine="NewActionsAdded = True";
_newactionsadded = __c.True;
 }else if(_newactionsadded==__c.False) { 
 //BA.debugLineNum = 402;BA.debugLine="f = f2";
_f = _f2;
 //BA.debugLineNum = 403;BA.debugLine="SetPosition(-1, 0)";
_setposition((float) (-1),(float) (0));
 //BA.debugLineNum = 404;BA.debugLine="NewActionsAdded = True";
_newactionsadded = __c.True;
 };
 }else if(_desty<0) { 
 //BA.debugLineNum = 407;BA.debugLine="Dim f2 As Float = 1 - (-DestY) / (State.UserY -";
_f2 = (float) (1-(-_desty)/(double)(_state.UserY /*float*/ -_desty));
 //BA.debugLineNum = 408;BA.debugLine="If NewActionsAdded And f2 < f Then";
if (_newactionsadded && _f2<_f) { 
 //BA.debugLineNum = 409;BA.debugLine="f = f2";
_f = _f2;
 //BA.debugLineNum = 410;BA.debugLine="Queue.RemoveAt(Queue.Size - 1)";
_queue.RemoveAt((int) (_queue.getSize()-1));
 //BA.debugLineNum = 411;BA.debugLine="SetPosition(-1, mHeight)";
_setposition((float) (-1),(float) (_mheight));
 //BA.debugLineNum = 412;BA.debugLine="NewActionsAdded = True";
_newactionsadded = __c.True;
 }else if(_newactionsadded==__c.False) { 
 //BA.debugLineNum = 414;BA.debugLine="f = f2";
_f = _f2;
 //BA.debugLineNum = 415;BA.debugLine="SetPosition(-1, mHeight)";
_setposition((float) (-1),(float) (_mheight));
 //BA.debugLineNum = 416;BA.debugLine="NewActionsAdded = True";
_newactionsadded = __c.True;
 };
 };
 //BA.debugLineNum = 419;BA.debugLine="If NewActionsAdded Then";
if (_newactionsadded) { 
 //BA.debugLineNum = 420;BA.debugLine="If f = 0 Then f = 0.0001";
if (_f==0) { 
_f = (float) (0.0001);};
 //BA.debugLineNum = 421;BA.debugLine="TA.Duration = TA.Duration * f";
_ta.Duration /*int*/  = (int) (_ta.Duration /*int*/ *_f);
 //BA.debugLineNum = 422;BA.debugLine="TA.Param1 = TA.Param1 * f";
_ta.Param1 /*float*/  = (float) (_ta.Param1 /*float*/ *_f);
 //BA.debugLineNum = 423;BA.debugLine="MoveForward((1 - f) * TA.Param1 / f)";
_moveforward((float) ((1-_f)*_ta.Param1 /*float*/ /(double)_f));
 //BA.debugLineNum = 424;BA.debugLine="For i = 1 To 2";
{
final int step46 = 1;
final int limit46 = (int) (2);
_i = (int) (1) ;
for (;_i <= limit46 ;_i = _i + step46 ) {
 //BA.debugLineNum = 425;BA.debugLine="Dim t As TurtleAction = Queue.Get(Queue.Size -";
_t = (b4a.example.b4xturtle._turtleaction)(_queue.Get((int) (_queue.getSize()-3+_i)));
 //BA.debugLineNum = 426;BA.debugLine="Queue.RemoveAt(Queue.Size - 3 + i)";
_queue.RemoveAt((int) (_queue.getSize()-3+_i));
 //BA.debugLineNum = 427;BA.debugLine="Queue.InsertAt(i, t)";
_queue.InsertAt(_i,(Object)(_t));
 }
};
 };
 //BA.debugLineNum = 430;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 432;BA.debugLine="Dim StartX As Float = TA.Extra.Get(0)";
_startx = (float)(BA.ObjectToNumber(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (0))));
 //BA.debugLineNum = 433;BA.debugLine="Dim StartY As Float = TA.Extra.Get(1)";
_starty = (float)(BA.ObjectToNumber(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (1))));
 //BA.debugLineNum = 434;BA.debugLine="Dim StageFixed As Float = Min(1, Stage + 0.01)";
_stagefixed = (float) (__c.Min(1,_stage+0.01));
 //BA.debugLineNum = 435;BA.debugLine="Dim X As Float = StartX + CosD(State.Degree) * TA";
_x = (float) (_startx+__c.CosD(_state.Degree /*float*/ )*_ta.Param1 /*float*/ *_stagefixed);
 //BA.debugLineNum = 436;BA.debugLine="Dim Y As Float = StartY + SinD(State.Degree) * TA";
_y = (float) (_starty+__c.SinD(_state.Degree /*float*/ )*_ta.Param1 /*float*/ *_stagefixed);
 //BA.debugLineNum = 437;BA.debugLine="If State.PenDown Then";
if (_state.PenDown /*boolean*/ ) { 
 //BA.debugLineNum = 438;BA.debugLine="GetLayer.DrawLine(UserToCanvas(State.UserX), Use";
_getlayer().DrawLine(_usertocanvas(_state.UserX /*float*/ ),_usertocanvas(_state.UserY /*float*/ ),_usertocanvas(_x),_usertocanvas(_y),_state.PenColor /*int*/ ,_usertocanvas(_state.PenThickness /*float*/ ));
 };
 //BA.debugLineNum = 440;BA.debugLine="If State.TrackPolygon Then";
if (_state.TrackPolygon /*boolean*/ ) { 
 //BA.debugLineNum = 441;BA.debugLine="State.PolygonPoints.Add(Array As Float(UserToCan";
_state.PolygonPoints /*anywheresoftware.b4a.objects.collections.List*/ .Add((Object)(new float[]{_usertocanvas(_x),_usertocanvas(_y)}));
 };
 //BA.debugLineNum = 443;BA.debugLine="State.UserX = StartX + CosD(State.Degree) * TA.Pa";
_state.UserX /*float*/  = (float) (_startx+__c.CosD(_state.Degree /*float*/ )*_ta.Param1 /*float*/ *_stage);
 //BA.debugLineNum = 444;BA.debugLine="State.UserY = StartY + SinD(State.Degree) * TA.Pa";
_state.UserY /*float*/  = (float) (_starty+__c.SinD(_state.Degree /*float*/ )*_ta.Param1 /*float*/ *_stage);
 //BA.debugLineNum = 445;BA.debugLine="DrawTurtle";
_drawturtle();
 //BA.debugLineNum = 446;BA.debugLine="RefreshMain";
_refreshmain();
 //BA.debugLineNum = 447;BA.debugLine="End Sub";
return "";
}
public float  _getangle() throws Exception{
 //BA.debugLineNum = 521;BA.debugLine="Public Sub GetAngle As Float";
 //BA.debugLineNum = 522;BA.debugLine="Return State.Degree";
if (true) return _state.Degree /*float*/ ;
 //BA.debugLineNum = 523;BA.debugLine="End Sub";
return 0f;
}
public int  _getcurrentlayer() throws Exception{
 //BA.debugLineNum = 496;BA.debugLine="Public Sub GetCurrentLayer As Int";
 //BA.debugLineNum = 497;BA.debugLine="Return State.CanvasLayer";
if (true) return _state.CanvasLayer /*int*/ ;
 //BA.debugLineNum = 498;BA.debugLine="End Sub";
return 0;
}
public int  _getheight() throws Exception{
 //BA.debugLineNum = 786;BA.debugLine="Public Sub getHeight As Int";
 //BA.debugLineNum = 787;BA.debugLine="Return mHeight";
if (true) return _mheight;
 //BA.debugLineNum = 788;BA.debugLine="End Sub";
return 0;
}
public boolean  _getismoving() throws Exception{
 //BA.debugLineNum = 214;BA.debugLine="Public Sub getIsMoving As Boolean";
 //BA.debugLineNum = 215;BA.debugLine="Return Queue.Size > 0";
if (true) return _queue.getSize()>0;
 //BA.debugLineNum = 216;BA.debugLine="End Sub";
return false;
}
public anywheresoftware.b4a.objects.B4XCanvas  _getlayer() throws Exception{
 //BA.debugLineNum = 850;BA.debugLine="Private Sub GetLayer As B4XCanvas";
 //BA.debugLineNum = 851;BA.debugLine="Return Layers.Get(State.CanvasLayer)";
if (true) return (anywheresoftware.b4a.objects.B4XCanvas)(_layers.Get(_state.CanvasLayer /*int*/ ));
 //BA.debugLineNum = 852;BA.debugLine="End Sub";
return null;
}
public int  _getpencolor() throws Exception{
 //BA.debugLineNum = 305;BA.debugLine="Public Sub GetPenColor As Int";
 //BA.debugLineNum = 306;BA.debugLine="Return State.PenColor";
if (true) return _state.PenColor /*int*/ ;
 //BA.debugLineNum = 307;BA.debugLine="End Sub";
return 0;
}
public int  _getwidth() throws Exception{
 //BA.debugLineNum = 782;BA.debugLine="Public Sub getWidth As Int";
 //BA.debugLineNum = 783;BA.debugLine="Return mWidth";
if (true) return _mwidth;
 //BA.debugLineNum = 784;BA.debugLine="End Sub";
return 0;
}
public float  _getx() throws Exception{
 //BA.debugLineNum = 501;BA.debugLine="Public Sub GetX As Float";
 //BA.debugLineNum = 502;BA.debugLine="Return State.UserX";
if (true) return _state.UserX /*float*/ ;
 //BA.debugLineNum = 503;BA.debugLine="End Sub";
return 0f;
}
public float  _gety() throws Exception{
 //BA.debugLineNum = 511;BA.debugLine="Public Sub GetY As Float";
 //BA.debugLineNum = 512;BA.debugLine="Return State.UserY";
if (true) return _state.UserY /*float*/ ;
 //BA.debugLineNum = 513;BA.debugLine="End Sub";
return 0f;
}
public b4a.example.b4xturtle  _home() throws Exception{
 //BA.debugLineNum = 266;BA.debugLine="Public Sub Home As B4XTurtle";
 //BA.debugLineNum = 267;BA.debugLine="Return AddAction(CreateTurtleAction(0, 0, \"Home_A";
if (true) return _addaction(_createturtleaction((int) (0),(float) (0),"Home_Action"));
 //BA.debugLineNum = 268;BA.debugLine="End Sub";
return null;
}
public String  _home_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
 //BA.debugLineNum = 364;BA.debugLine="Private Sub Home_Action (TA As TurtleAction, Stage";
 //BA.debugLineNum = 365;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 366;BA.debugLine="State.Degree = 0";
_state.Degree /*float*/  = (float) (0);
 //BA.debugLineNum = 367;BA.debugLine="State.UserX = mWidth / 2";
_state.UserX /*float*/  = (float) (_mwidth/(double)2);
 //BA.debugLineNum = 368;BA.debugLine="State.UserY = mHeight / 2";
_state.UserY /*float*/  = (float) (_mheight/(double)2);
 };
 //BA.debugLineNum = 370;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba,Object _callback,String _eventname) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 46;BA.debugLine="Public Sub Initialize (Callback As Object, EventNa";
 //BA.debugLineNum = 47;BA.debugLine="mEventName = EventName";
_meventname = _eventname;
 //BA.debugLineNum = 48;BA.debugLine="mCallBack = Callback";
_mcallback = _callback;
 //BA.debugLineNum = 49;BA.debugLine="Queue.Initialize";
_queue.Initialize();
 //BA.debugLineNum = 50;BA.debugLine="MainTimer.Initialize(\"MainTimer\", TimerInterval)";
_maintimer.Initialize(ba,"MainTimer",(long) (_timerinterval));
 //BA.debugLineNum = 51;BA.debugLine="State = CreateTurtleState(100, 100, 0, True, xui.";
_state = _createturtlestate((float) (100),(float) (100),(float) (0),__c.True,_xui.Color_Black,(float) (2),(float) (1),_xui.CreateDefaultFont((float) (20)),"CENTER",__c.True,__c.False,(int) (0));
 //BA.debugLineNum = 52;BA.debugLine="StatesStack.Initialize";
_statesstack.Initialize();
 //BA.debugLineNum = 53;BA.debugLine="Layers.Initialize";
_layers.Initialize();
 //BA.debugLineNum = 57;BA.debugLine="End Sub";
return "";
}
public String  _maintimer_tick() throws Exception{
 //BA.debugLineNum = 146;BA.debugLine="Private Sub MainTimer_Tick";
 //BA.debugLineNum = 147;BA.debugLine="ActionsLoop";
_actionsloop();
 //BA.debugLineNum = 148;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _movebackward(float _distance) throws Exception{
 //BA.debugLineNum = 261;BA.debugLine="Public Sub MoveBackward (Distance As Float) As B4X";
 //BA.debugLineNum = 262;BA.debugLine="Return MoveForward(-Distance)";
if (true) return _moveforward((float) (-_distance));
 //BA.debugLineNum = 263;BA.debugLine="End Sub";
return null;
}
public b4a.example.b4xturtle  _moveforward(float _distance) throws Exception{
 //BA.debugLineNum = 373;BA.debugLine="Public Sub MoveForward (Distance As Float) As B4XT";
 //BA.debugLineNum = 374;BA.debugLine="Return AddAction(CreateTurtleAction(Abs(Distance)";
if (true) return _addaction(_createturtleaction((int) (__c.Abs(_distance)/(double)_distancepersecond*1000),_distance,"Forward_Action"));
 //BA.debugLineNum = 375;BA.debugLine="End Sub";
return null;
}
public b4a.example.b4xturtle  _moveto(float _x,float _y) throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
 //BA.debugLineNum = 470;BA.debugLine="Public Sub MoveTo(X As Float, Y As Float) As B4XTu";
 //BA.debugLineNum = 471;BA.debugLine="Dim ta As TurtleAction = CreateTurtleAction(0, 0,";
_ta = _createturtleaction((int) (0),(float) (0),"MoveTo_Action");
 //BA.debugLineNum = 472;BA.debugLine="ta.Extra = Array(X, Y)";
_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/  = anywheresoftware.b4a.keywords.Common.ArrayToList(new Object[]{(Object)(_x),(Object)(_y)});
 //BA.debugLineNum = 473;BA.debugLine="Return AddAction(ta)";
if (true) return _addaction(_ta);
 //BA.debugLineNum = 474;BA.debugLine="End Sub";
return null;
}
public String  _moveto_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
float _dx = 0f;
float _dy = 0f;
float _newdegree = 0f;
float _d2 = 0f;
float _delta = 0f;
int _i = 0;
 //BA.debugLineNum = 476;BA.debugLine="Private Sub MoveTo_Action (TA As TurtleAction, Sta";
 //BA.debugLineNum = 477;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 478;BA.debugLine="Dim dx As Float = TA.Extra.Get(0) - State.UserX";
_dx = (float) ((double)(BA.ObjectToNumber(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (0))))-_state.UserX /*float*/ );
 //BA.debugLineNum = 479;BA.debugLine="Dim dy As Float = TA.Extra.Get(1) - State.UserY";
_dy = (float) ((double)(BA.ObjectToNumber(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (1))))-_state.UserY /*float*/ );
 //BA.debugLineNum = 480;BA.debugLine="Dim NewDegree As Float = ATan2D(dy, dx)";
_newdegree = (float) (__c.ATan2D(_dy,_dx));
 //BA.debugLineNum = 481;BA.debugLine="Dim d2 As Float = State.Degree";
_d2 = _state.Degree /*float*/ ;
 //BA.debugLineNum = 482;BA.debugLine="If NewDegree < d2 Then NewDegree = NewDegree + 3";
if (_newdegree<_d2) { 
_newdegree = (float) (_newdegree+360);};
 //BA.debugLineNum = 483;BA.debugLine="Dim delta As Float = NewDegree - d2";
_delta = (float) (_newdegree-_d2);
 //BA.debugLineNum = 484;BA.debugLine="If delta >= 180 Then delta = delta - 360";
if (_delta>=180) { 
_delta = (float) (_delta-360);};
 //BA.debugLineNum = 485;BA.debugLine="TurnRight(delta)";
_turnright(_delta);
 //BA.debugLineNum = 486;BA.debugLine="MoveForward(Sqrt(Power(dy, 2) + Power(dx, 2)))";
_moveforward((float) (__c.Sqrt(__c.Power(_dy,2)+__c.Power(_dx,2))));
 //BA.debugLineNum = 487;BA.debugLine="For i = 1 To 2";
{
final int step11 = 1;
final int limit11 = (int) (2);
_i = (int) (1) ;
for (;_i <= limit11 ;_i = _i + step11 ) {
 //BA.debugLineNum = 488;BA.debugLine="Dim TA As TurtleAction = Queue.Get(Queue.Size -";
_ta = (b4a.example.b4xturtle._turtleaction)(_queue.Get((int) (_queue.getSize()-1)));
 //BA.debugLineNum = 489;BA.debugLine="Queue.RemoveAt(Queue.Size - 1)";
_queue.RemoveAt((int) (_queue.getSize()-1));
 //BA.debugLineNum = 490;BA.debugLine="Queue.InsertAt(1, TA)";
_queue.InsertAt((int) (1),(Object)(_ta));
 }
};
 };
 //BA.debugLineNum = 493;BA.debugLine="End Sub";
return "";
}
public String  _panel1_touch(int _action,float _x,float _y) throws Exception{
 //BA.debugLineNum = 790;BA.debugLine="Private Sub Panel1_Touch (Action As Int, X As Floa";
 //BA.debugLineNum = 795;BA.debugLine="If Action <> Panel1.TOUCH_ACTION_MOVE_NOTOUCH The";
if (_action!=_panel1.TOUCH_ACTION_MOVE_NOTOUCH) { 
 //BA.debugLineNum = 796;BA.debugLine="CallSub2(mCallBack, mEventName & \"_Touch\", Creat";
__c.CallSubNew2(ba,_mcallback,_meventname+"_Touch",(Object)(_createturtletouchargs((float) (_x/(double)_xui.getScale()),(float) (_y/(double)_xui.getScale()),_action==_panel1.TOUCH_ACTION_UP,_action==_panel1.TOUCH_ACTION_DOWN,_action==_panel1.TOUCH_ACTION_MOVE)));
 };
 //BA.debugLineNum = 799;BA.debugLine="End Sub";
return "";
}
public String  _pause() throws Exception{
 //BA.debugLineNum = 205;BA.debugLine="Public Sub Pause";
 //BA.debugLineNum = 206;BA.debugLine="MainTimer.Enabled = False";
_maintimer.setEnabled(__c.False);
 //BA.debugLineNum = 207;BA.debugLine="End Sub";
return "";
}
public String  _pencolor_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
 //BA.debugLineNum = 309;BA.debugLine="Private Sub PenColor_Action (ta As TurtleAction, S";
 //BA.debugLineNum = 310;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 311;BA.debugLine="State.PenColor = ta.Extra.Get(0)";
_state.PenColor /*int*/  = (int)(BA.ObjectToNumber(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (0))));
 };
 //BA.debugLineNum = 313;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _pendown() throws Exception{
 //BA.debugLineNum = 320;BA.debugLine="Public Sub PenDown As B4XTurtle";
 //BA.debugLineNum = 321;BA.debugLine="Return AddAction(CreateTurtleAction(0, 1, \"PenUpD";
if (true) return _addaction(_createturtleaction((int) (0),(float) (1),"PenUpDown_Action"));
 //BA.debugLineNum = 322;BA.debugLine="End Sub";
return null;
}
public b4a.example.b4xturtle  _penup() throws Exception{
 //BA.debugLineNum = 316;BA.debugLine="Public Sub PenUp As B4XTurtle";
 //BA.debugLineNum = 317;BA.debugLine="Return AddAction(CreateTurtleAction(0, 0, \"PenUpD";
if (true) return _addaction(_createturtleaction((int) (0),(float) (0),"PenUpDown_Action"));
 //BA.debugLineNum = 318;BA.debugLine="End Sub";
return null;
}
public String  _penupdown_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
 //BA.debugLineNum = 324;BA.debugLine="Private Sub PenUpDown_Action (TA As TurtleAction,";
 //BA.debugLineNum = 325;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 326;BA.debugLine="State.PenDown = TA.Param1 = 1";
_state.PenDown /*boolean*/  = _ta.Param1 /*float*/ ==1;
 };
 //BA.debugLineNum = 328;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _popstate() throws Exception{
 //BA.debugLineNum = 336;BA.debugLine="Public Sub PopState As B4XTurtle";
 //BA.debugLineNum = 337;BA.debugLine="Return AddAction(CreateTurtleAction(0, 1, \"PushSt";
if (true) return _addaction(_createturtleaction((int) (0),(float) (1),"PushState_Action"));
 //BA.debugLineNum = 338;BA.debugLine="End Sub";
return null;
}
public String  _preparelayers() throws Exception{
 //BA.debugLineNum = 130;BA.debugLine="Private Sub PrepareLayers";
 //BA.debugLineNum = 131;BA.debugLine="If xui.IsB4A Then";
if (_xui.getIsB4A()) { 
 //BA.debugLineNum = 132;BA.debugLine="mTurtleBC.Initialize(Panel1.Width, Panel1.Height";
_mturtlebc._initialize(ba,_panel1.getWidth(),_panel1.getHeight());
 }else {
 //BA.debugLineNum = 134;BA.debugLine="mTurtleBC.Initialize(Panel1.Width * bcScale, Pan";
_mturtlebc._initialize(ba,(int) (_panel1.getWidth()*_bcscale),(int) (_panel1.getHeight()*_bcscale));
 };
 //BA.debugLineNum = 136;BA.debugLine="TransparentTurtleLayerBrush = mTurtleBC.CreateBru";
_transparentturtlelayerbrush = _mturtlebc._createbrushfromcolor(_xui.Color_Transparent);
 //BA.debugLineNum = 137;BA.debugLine="TurtleBrush = mTurtleBC.CreateBrushFromColor(Turt";
_turtlebrush = _mturtlebc._createbrushfromcolor(_turtlecolor);
 //BA.debugLineNum = 138;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _pushstate() throws Exception{
 //BA.debugLineNum = 331;BA.debugLine="Public Sub PushState As B4XTurtle";
 //BA.debugLineNum = 332;BA.debugLine="Return AddAction(CreateTurtleAction(0, 0, \"PushSt";
if (true) return _addaction(_createturtleaction((int) (0),(float) (0),"PushState_Action"));
 //BA.debugLineNum = 333;BA.debugLine="End Sub";
return null;
}
public String  _pushstate_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
boolean _push = false;
b4a.example.b4xturtle._turtlestate _newstate = null;
 //BA.debugLineNum = 340;BA.debugLine="Private Sub PushState_Action (TA As TurtleAction,";
 //BA.debugLineNum = 341;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 342;BA.debugLine="Dim push As Boolean = TA.Param1 = 0";
_push = _ta.Param1 /*float*/ ==0;
 //BA.debugLineNum = 343;BA.debugLine="If push Then";
if (_push) { 
 //BA.debugLineNum = 344;BA.debugLine="Dim NewState As TurtleState = CreateTurtleState";
_newstate = _createturtlestate(_state.UserX /*float*/ ,_state.UserY /*float*/ ,_state.Degree /*float*/ ,_state.PenDown /*boolean*/ ,_state.PenColor /*int*/ ,_state.PenThickness /*float*/ ,_state.SpeedFactor /*float*/ ,_state.Fnt /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/ ,_state.Alignment /*String*/ ,_state.TurtleVisible /*boolean*/ ,_state.RabbitMode /*boolean*/ ,_state.CanvasLayer /*int*/ );
 //BA.debugLineNum = 347;BA.debugLine="StatesStack.Add(State)";
_statesstack.Add((Object)(_state));
 //BA.debugLineNum = 348;BA.debugLine="State = NewState";
_state = _newstate;
 }else {
 //BA.debugLineNum = 350;BA.debugLine="State = StatesStack.Get(StatesStack.Size - 1)";
_state = (b4a.example.b4xturtle._turtlestate)(_statesstack.Get((int) (_statesstack.getSize()-1)));
 //BA.debugLineNum = 351;BA.debugLine="StatesStack.RemoveAt(StatesStack.Size - 1)";
_statesstack.RemoveAt((int) (_statesstack.getSize()-1));
 };
 };
 //BA.debugLineNum = 354;BA.debugLine="End Sub";
return "";
}
public void  _rabbit_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
ResumableSub_Rabbit_Action rsub = new ResumableSub_Rabbit_Action(this,_ta,_stage);
rsub.resume(ba, null);
}
public static class ResumableSub_Rabbit_Action extends BA.ResumableSub {
public ResumableSub_Rabbit_Action(b4a.example.b4xturtle parent,b4a.example.b4xturtle._turtleaction _ta,float _stage) {
this.parent = parent;
this._ta = _ta;
this._stage = _stage;
}
b4a.example.b4xturtle parent;
b4a.example.b4xturtle._turtleaction _ta;
float _stage;
boolean _newmode = false;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 675;BA.debugLine="If Stage = 1 Then";
if (true) break;

case 1:
//if
this.state = 16;
if (_stage==1) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 676;BA.debugLine="Dim NewMode As Boolean = TA.Param1 = 1";
_newmode = _ta.Param1 /*float*/ ==1;
 //BA.debugLineNum = 677;BA.debugLine="If NewMode = State.RabbitMode Then Return";
if (true) break;

case 4:
//if
this.state = 9;
if (_newmode==parent._state.RabbitMode /*boolean*/ ) { 
this.state = 6;
;}if (true) break;

case 6:
//C
this.state = 9;
if (true) return ;
if (true) break;

case 9:
//C
this.state = 10;
;
 //BA.debugLineNum = 678;BA.debugLine="State.RabbitMode = NewMode";
parent._state.RabbitMode /*boolean*/  = _newmode;
 //BA.debugLineNum = 679;BA.debugLine="If State.RabbitMode Then";
if (true) break;

case 10:
//if
this.state = 15;
if (parent._state.RabbitMode /*boolean*/ ) { 
this.state = 12;
}else {
this.state = 14;
}if (true) break;

case 12:
//C
this.state = 15;
 //BA.debugLineNum = 680;BA.debugLine="Sleep(0)";
parent.__c.Sleep(ba,this,(int) (0));
this.state = 17;
return;
case 17:
//C
this.state = 15;
;
 //BA.debugLineNum = 681;BA.debugLine="RabbitLoop";
parent._rabbitloop();
 if (true) break;

case 14:
//C
this.state = 15;
 //BA.debugLineNum = 683;BA.debugLine="Resume";
parent._resume();
 if (true) break;

case 15:
//C
this.state = 16;
;
 if (true) break;

case 16:
//C
this.state = -1;
;
 //BA.debugLineNum = 686;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _rabbitloop() throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
 //BA.debugLineNum = 185;BA.debugLine="Private Sub RabbitLoop";
 //BA.debugLineNum = 186;BA.debugLine="If RabbitLoopRunning Then Return";
if (_rabbitlooprunning) { 
if (true) return "";};
 //BA.debugLineNum = 187;BA.debugLine="RabbitLoopRunning = True";
_rabbitlooprunning = __c.True;
 //BA.debugLineNum = 188;BA.debugLine="Do While Queue.Size > 0 And State.RabbitMode";
while (_queue.getSize()>0 && _state.RabbitMode /*boolean*/ ) {
 //BA.debugLineNum = 189;BA.debugLine="Dim ta As TurtleAction = Queue.Get(0)";
_ta = (b4a.example.b4xturtle._turtleaction)(_queue.Get((int) (0)));
 //BA.debugLineNum = 190;BA.debugLine="RunAction(ta, 0)";
_runaction(_ta,(float) (0));
 //BA.debugLineNum = 191;BA.debugLine="RunAction(ta, 1)";
_runaction(_ta,(float) (1));
 //BA.debugLineNum = 192;BA.debugLine="Queue.RemoveAt(0)";
_queue.RemoveAt((int) (0));
 }
;
 //BA.debugLineNum = 194;BA.debugLine="RabbitLoopRunning = False";
_rabbitlooprunning = __c.False;
 //BA.debugLineNum = 195;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _rabbitmode() throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
 //BA.debugLineNum = 658;BA.debugLine="Public Sub RabbitMode As B4XTurtle";
 //BA.debugLineNum = 659;BA.debugLine="Dim ta As TurtleAction = CreateTurtleAction(0, 1,";
_ta = _createturtleaction((int) (0),(float) (1),"Rabbit_Action");
 //BA.debugLineNum = 660;BA.debugLine="If Queue.Size = 0 Then";
if (_queue.getSize()==0) { 
 //BA.debugLineNum = 661;BA.debugLine="Rabbit_Action(ta, 1)";
_rabbit_action(_ta,(float) (1));
 //BA.debugLineNum = 662;BA.debugLine="Return Me";
if (true) return (b4a.example.b4xturtle)(this);
 }else {
 //BA.debugLineNum = 664;BA.debugLine="Return AddAction(ta)";
if (true) return _addaction(_ta);
 };
 //BA.debugLineNum = 666;BA.debugLine="End Sub";
return null;
}
public int  _randomcolor() throws Exception{
 //BA.debugLineNum = 913;BA.debugLine="Public Sub RandomColor As Int";
 //BA.debugLineNum = 914;BA.debugLine="Return Rnd(0xff000000, 0xffffffff)";
if (true) return __c.Rnd(((int)0xff000000),((int)0xffffffff));
 //BA.debugLineNum = 915;BA.debugLine="End Sub";
return 0;
}
public String  _refreshmain() throws Exception{
 //BA.debugLineNum = 449;BA.debugLine="Private Sub RefreshMain";
 //BA.debugLineNum = 450;BA.debugLine="GetLayer.Invalidate";
_getlayer().Invalidate();
 //BA.debugLineNum = 451;BA.debugLine="End Sub";
return "";
}
public void  _refreshturtleafterloop() throws Exception{
ResumableSub_RefreshTurtleAfterLoop rsub = new ResumableSub_RefreshTurtleAfterLoop(this);
rsub.resume(ba, null);
}
public static class ResumableSub_RefreshTurtleAfterLoop extends BA.ResumableSub {
public ResumableSub_RefreshTurtleAfterLoop(b4a.example.b4xturtle parent) {
this.parent = parent;
}
b4a.example.b4xturtle parent;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 198;BA.debugLine="Do While TurtleBCIsDrawing";
if (true) break;

case 1:
//do while
this.state = 4;
while (parent._turtlebcisdrawing) {
this.state = 3;
if (true) break;
}
if (true) break;

case 3:
//C
this.state = 1;
 //BA.debugLineNum = 199;BA.debugLine="Sleep(10)";
parent.__c.Sleep(ba,this,(int) (10));
this.state = 5;
return;
case 5:
//C
this.state = 1;
;
 if (true) break;

case 4:
//C
this.state = -1;
;
 //BA.debugLineNum = 201;BA.debugLine="DrawTurtle";
parent._drawturtle();
 //BA.debugLineNum = 202;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _resume() throws Exception{
 //BA.debugLineNum = 210;BA.debugLine="Public Sub Resume";
 //BA.debugLineNum = 211;BA.debugLine="If Ready And Queue.Size > 0 Then MainTimer.Enable";
if (_ready && _queue.getSize()>0) { 
_maintimer.setEnabled(__c.True);};
 //BA.debugLineNum = 212;BA.debugLine="End Sub";
return "";
}
public String  _right_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
 //BA.debugLineNum = 688;BA.debugLine="Private Sub Right_Action (TA As TurtleAction, Stag";
 //BA.debugLineNum = 689;BA.debugLine="If Stage = 0 Then";
if (_stage==0) { 
 //BA.debugLineNum = 690;BA.debugLine="TA.Extra = Array(State.Degree)";
_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/  = anywheresoftware.b4a.keywords.Common.ArrayToList(new Object[]{(Object)(_state.Degree /*float*/ )});
 }else if(_stage==1) { 
 //BA.debugLineNum = 692;BA.debugLine="State.Degree = TA.Extra.Get(0) + TA.Param1";
_state.Degree /*float*/  = (float) ((double)(BA.ObjectToNumber(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (0))))+_ta.Param1 /*float*/ );
 //BA.debugLineNum = 696;BA.debugLine="State.Degree = ((State.Degree Mod 360) + 360) Mo";
_state.Degree /*float*/  = (float) (((_state.Degree /*float*/ %360)+360)%360);
 }else {
 //BA.debugLineNum = 699;BA.debugLine="State.Degree = TA.Extra.Get(0) + TA.Param1 * Sta";
_state.Degree /*float*/  = (float) ((double)(BA.ObjectToNumber(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (0))))+_ta.Param1 /*float*/ *_stage);
 };
 //BA.debugLineNum = 701;BA.debugLine="DrawTurtle";
_drawturtle();
 //BA.debugLineNum = 702;BA.debugLine="End Sub";
return "";
}
public String  _runaction(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
 //BA.debugLineNum = 218;BA.debugLine="Private Sub RunAction (TA As TurtleAction, Stage A";
 //BA.debugLineNum = 219;BA.debugLine="If TA.RunSub = \"Forward_Action\" Then";
if ((_ta.RunSub /*String*/ ).equals("Forward_Action")) { 
 //BA.debugLineNum = 220;BA.debugLine="Forward_Action(TA, Stage)";
_forward_action(_ta,_stage);
 }else if((_ta.RunSub /*String*/ ).equals("Right_Action")) { 
 //BA.debugLineNum = 222;BA.debugLine="Right_Action(TA, Stage)";
_right_action(_ta,_stage);
 }else if((_ta.RunSub /*String*/ ).equals("MoveTo_Action")) { 
 //BA.debugLineNum = 224;BA.debugLine="MoveTo_Action(TA, Stage)";
_moveto_action(_ta,_stage);
 }else {
 //BA.debugLineNum = 226;BA.debugLine="CallSub3(Me, TA.RunSub, TA, Stage)";
__c.CallSubNew3(ba,this,_ta.RunSub /*String*/ ,(Object)(_ta),(Object)(_stage));
 };
 //BA.debugLineNum = 228;BA.debugLine="End Sub";
return "";
}
public String  _setandaddtoqueue(int _x,int _y,anywheresoftware.b4a.objects.collections.List _xx,anywheresoftware.b4a.objects.collections.List _yy,b4a.example.bitmapcreator._premultipliedcolor _tpm,b4a.example.bitmapcreator._premultipliedcolor _rpm) throws Exception{
b4a.example.bitmapcreator._premultipliedcolor _temp = null;
 //BA.debugLineNum = 854;BA.debugLine="Private Sub SetAndAddToQueue (x As Int, y As Int,";
 //BA.debugLineNum = 855;BA.debugLine="If x < 0 Or x >= FloodBC.mWidth Or y < 0 Or y >=";
if (_x<0 || _x>=_floodbc._mwidth || _y<0 || _y>=_floodbc._mheight) { 
if (true) return "";};
 //BA.debugLineNum = 856;BA.debugLine="Dim temp As PremultipliedColor";
_temp = new b4a.example.bitmapcreator._premultipliedcolor();
 //BA.debugLineNum = 857;BA.debugLine="If ColorsEqual(FloodBC.GetPremultipliedColor(x, y";
if (_colorsequal(_floodbc._getpremultipliedcolor(_x,_y,_temp),_tpm)) { 
 //BA.debugLineNum = 858;BA.debugLine="FloodBC.SetPremultipliedColor(x, y, rpm)";
_floodbc._setpremultipliedcolor(_x,_y,_rpm);
 //BA.debugLineNum = 859;BA.debugLine="xx.Add(x)";
_xx.Add((Object)(_x));
 //BA.debugLineNum = 860;BA.debugLine="yy.Add(y)";
_yy.Add((Object)(_y));
 };
 //BA.debugLineNum = 862;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _setangle(float _degrees) throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
 //BA.debugLineNum = 645;BA.debugLine="Public Sub SetAngle (Degrees As Float) As B4XTurtl";
 //BA.debugLineNum = 646;BA.debugLine="Dim ta As TurtleAction = CreateTurtleAction(0, De";
_ta = _createturtleaction((int) (0),_degrees,"SetAngle_Action");
 //BA.debugLineNum = 647;BA.debugLine="Return AddAction(ta)";
if (true) return _addaction(_ta);
 //BA.debugLineNum = 648;BA.debugLine="End Sub";
return null;
}
public String  _setangle_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
 //BA.debugLineNum = 650;BA.debugLine="Private Sub SetAngle_Action (TA As TurtleAction, S";
 //BA.debugLineNum = 651;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 652;BA.debugLine="State.Degree = TA.Param1";
_state.Degree /*float*/  = _ta.Param1 /*float*/ ;
 //BA.debugLineNum = 653;BA.debugLine="DrawTurtle";
_drawturtle();
 };
 //BA.debugLineNum = 655;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _setcurrentlayer(int _layerindex) throws Exception{
 //BA.debugLineNum = 558;BA.debugLine="Public Sub SetCurrentLayer (LayerIndex As Int) As";
 //BA.debugLineNum = 559;BA.debugLine="Return AddAction(CreateTurtleAction(0, LayerIndex";
if (true) return _addaction(_createturtleaction((int) (0),(float) (_layerindex),"SetCurrentLayer_Action"));
 //BA.debugLineNum = 560;BA.debugLine="End Sub";
return null;
}
public String  _setcurrentlayer_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
int _index = 0;
 //BA.debugLineNum = 562;BA.debugLine="Private Sub SetCurrentLayer_Action (TA As TurtleAc";
 //BA.debugLineNum = 563;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 564;BA.debugLine="Dim index As Int = TA.Param1";
_index = (int) (_ta.Param1 /*float*/ );
 //BA.debugLineNum = 565;BA.debugLine="If index > Layers.Size - 1 Or index < 0 Then";
if (_index>_layers.getSize()-1 || _index<0) { 
 //BA.debugLineNum = 566;BA.debugLine="Log(\"Error: invalid layer index.\")";
__c.LogImpl("927197444","Error: invalid layer index.",0);
 //BA.debugLineNum = 567;BA.debugLine="index = Max(0, Min(index, Layers.Size - 1))";
_index = (int) (__c.Max(0,__c.Min(_index,_layers.getSize()-1)));
 };
 //BA.debugLineNum = 569;BA.debugLine="State.CanvasLayer = index";
_state.CanvasLayer /*int*/  = _index;
 };
 //BA.debugLineNum = 571;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _setfontandalignment(anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont _fnt,String _alignment) throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
 //BA.debugLineNum = 605;BA.debugLine="Public Sub SetFontAndAlignment (Fnt As B4XFont, Al";
 //BA.debugLineNum = 606;BA.debugLine="Dim ta As TurtleAction = CreateTurtleAction(0, 0,";
_ta = _createturtleaction((int) (0),(float) (0),"SetFontAndAlignment_Action");
 //BA.debugLineNum = 607;BA.debugLine="ta.Extra = Array(Fnt, Alignment)";
_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/  = anywheresoftware.b4a.keywords.Common.ArrayToList(new Object[]{(Object)(_fnt),(Object)(_alignment)});
 //BA.debugLineNum = 608;BA.debugLine="Return AddAction(ta)";
if (true) return _addaction(_ta);
 //BA.debugLineNum = 609;BA.debugLine="End Sub";
return null;
}
public String  _setfontandalignment_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
 //BA.debugLineNum = 611;BA.debugLine="Private Sub SetFontAndAlignment_Action (TA As Turt";
 //BA.debugLineNum = 612;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 613;BA.debugLine="State.Fnt = TA.Extra.Get(0)";
_state.Fnt /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont*/  = (anywheresoftware.b4a.objects.B4XViewWrapper.B4XFont)(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (0)));
 //BA.debugLineNum = 614;BA.debugLine="State.Alignment = TA.Extra.Get(1)";
_state.Alignment /*String*/  = BA.ObjectToString(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (1)));
 };
 //BA.debugLineNum = 616;BA.debugLine="End Sub";
return "";
}
public String  _setnumberoflayer_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
int _n = 0;
int _i = 0;
anywheresoftware.b4a.objects.B4XCanvas _cvs = null;
 //BA.debugLineNum = 538;BA.debugLine="Private Sub SetNumberOfLayer_Action (TA As TurtleA";
 //BA.debugLineNum = 539;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 540;BA.debugLine="Dim n As Int = Max(1, TA.Param1)";
_n = (int) (__c.Max(1,_ta.Param1 /*float*/ ));
 //BA.debugLineNum = 541;BA.debugLine="If n < Layers.Size Then";
if (_n<_layers.getSize()) { 
 //BA.debugLineNum = 542;BA.debugLine="For i = n To Layers.Size - 1";
{
final int step4 = 1;
final int limit4 = (int) (_layers.getSize()-1);
_i = _n ;
for (;_i <= limit4 ;_i = _i + step4 ) {
 //BA.debugLineNum = 543;BA.debugLine="Dim cvs As B4XCanvas = Layers.Get(Layers.Size";
_cvs = (anywheresoftware.b4a.objects.B4XCanvas)(_layers.Get((int) (_layers.getSize()-1)));
 //BA.debugLineNum = 544;BA.debugLine="cvs.TargetView.RemoveViewFromParent";
_cvs.getTargetView().RemoveViewFromParent();
 //BA.debugLineNum = 545;BA.debugLine="cvs.Release";
_cvs.Release();
 //BA.debugLineNum = 546;BA.debugLine="Layers.RemoveAt(Layers.Size - 1)";
_layers.RemoveAt((int) (_layers.getSize()-1));
 }
};
 }else if(_n>_layers.getSize()) { 
 //BA.debugLineNum = 549;BA.debugLine="For i = 1 To n - Layers.Size";
{
final int step11 = 1;
final int limit11 = (int) (_n-_layers.getSize());
_i = (int) (1) ;
for (;_i <= limit11 ;_i = _i + step11 ) {
 //BA.debugLineNum = 550;BA.debugLine="CreateCanvasLayer";
_createcanvaslayer();
 }
};
 };
 //BA.debugLineNum = 553;BA.debugLine="State.CanvasLayer = Min(State.CanvasLayer, Layer";
_state.CanvasLayer /*int*/  = (int) (__c.Min(_state.CanvasLayer /*int*/ ,_layers.getSize()-1));
 };
 //BA.debugLineNum = 555;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _setnumberoflayers(int _numberoflayers) throws Exception{
 //BA.debugLineNum = 534;BA.debugLine="Public Sub SetNumberOfLayers (NumberOfLayers As In";
 //BA.debugLineNum = 535;BA.debugLine="Return AddAction(CreateTurtleAction(0, NumberOfLa";
if (true) return _addaction(_createturtleaction((int) (0),(float) (_numberoflayers),"SetNumberOfLayer_Action"));
 //BA.debugLineNum = 536;BA.debugLine="End Sub";
return null;
}
public b4a.example.b4xturtle  _setpencolor(int _clr) throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
 //BA.debugLineNum = 276;BA.debugLine="Public Sub SetPenColor (Clr As Int) As B4XTurtle";
 //BA.debugLineNum = 277;BA.debugLine="Dim ta As TurtleAction = CreateTurtleAction(0, 0,";
_ta = _createturtleaction((int) (0),(float) (0),"PenColor_Action");
 //BA.debugLineNum = 278;BA.debugLine="ta.Extra = Array(Clr)";
_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/  = anywheresoftware.b4a.keywords.Common.ArrayToList(new Object[]{(Object)(_clr)});
 //BA.debugLineNum = 279;BA.debugLine="Return AddAction(ta)";
if (true) return _addaction(_ta);
 //BA.debugLineNum = 280;BA.debugLine="End Sub";
return null;
}
public b4a.example.b4xturtle  _setpensize(float _size) throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
 //BA.debugLineNum = 574;BA.debugLine="Public Sub SetPenSize(Size As Float) As B4XTurtle";
 //BA.debugLineNum = 575;BA.debugLine="Dim ta As TurtleAction = CreateTurtleAction(0, Si";
_ta = _createturtleaction((int) (0),_size,"SetPenSize_Action");
 //BA.debugLineNum = 576;BA.debugLine="Return AddAction(ta)";
if (true) return _addaction(_ta);
 //BA.debugLineNum = 577;BA.debugLine="End Sub";
return null;
}
public String  _setpensize_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
 //BA.debugLineNum = 579;BA.debugLine="Private Sub SetPenSize_Action (TA As TurtleAction,";
 //BA.debugLineNum = 580;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 581;BA.debugLine="State.PenThickness = TA.Param1";
_state.PenThickness /*float*/  = _ta.Param1 /*float*/ ;
 //BA.debugLineNum = 582;BA.debugLine="DrawTurtle";
_drawturtle();
 };
 //BA.debugLineNum = 584;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _setposition(float _x,float _y) throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
 //BA.debugLineNum = 463;BA.debugLine="Private Sub SetPosition (X As Float, Y As Float) A";
 //BA.debugLineNum = 464;BA.debugLine="Dim ta As TurtleAction = CreateTurtleAction(0, 0,";
_ta = _createturtleaction((int) (0),(float) (0),"SetPosition_Action");
 //BA.debugLineNum = 465;BA.debugLine="ta.Extra = Array(X, Y)";
_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/  = anywheresoftware.b4a.keywords.Common.ArrayToList(new Object[]{(Object)(_x),(Object)(_y)});
 //BA.debugLineNum = 466;BA.debugLine="Return AddAction(ta)";
if (true) return _addaction(_ta);
 //BA.debugLineNum = 467;BA.debugLine="End Sub";
return null;
}
public String  _setposition_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
 //BA.debugLineNum = 525;BA.debugLine="Private Sub SetPosition_Action (TA As TurtleAction";
 //BA.debugLineNum = 526;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 527;BA.debugLine="If TA.Extra.Get(0) >= 0 Then State.UserX = Max(0";
if ((double)(BA.ObjectToNumber(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (0))))>=0) { 
_state.UserX /*float*/  = (float) (__c.Max(0,__c.Min(_mwidth,(double)(BA.ObjectToNumber(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (0)))))));};
 //BA.debugLineNum = 528;BA.debugLine="If TA.Extra.Get(1) >= 0 Then State.UserY = Max(0";
if ((double)(BA.ObjectToNumber(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (1))))>=0) { 
_state.UserY /*float*/  = (float) (__c.Max(0,__c.Min(_mheight,(double)(BA.ObjectToNumber(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (1)))))));};
 //BA.debugLineNum = 529;BA.debugLine="DrawTurtle";
_drawturtle();
 };
 //BA.debugLineNum = 531;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _setspeedfactor(float _factor) throws Exception{
 //BA.debugLineNum = 635;BA.debugLine="Public Sub SetSpeedFactor(Factor As Float) As B4XT";
 //BA.debugLineNum = 636;BA.debugLine="Return AddAction(CreateTurtleAction(0, Factor, \"S";
if (true) return _addaction(_createturtleaction((int) (0),_factor,"SetSpeedFactor_Action"));
 //BA.debugLineNum = 637;BA.debugLine="End Sub";
return null;
}
public String  _setspeedfactor_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
 //BA.debugLineNum = 639;BA.debugLine="Private Sub SetSpeedFactor_Action (TA As TurtleAct";
 //BA.debugLineNum = 640;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 641;BA.debugLine="State.SpeedFactor = TA.Param1";
_state.SpeedFactor /*float*/  = _ta.Param1 /*float*/ ;
 };
 //BA.debugLineNum = 643;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _setturtlevisible(boolean _visible) throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
 //BA.debugLineNum = 619;BA.debugLine="Public Sub SetTurtleVisible (Visible As Boolean) A";
 //BA.debugLineNum = 620;BA.debugLine="Dim ta As TurtleAction = CreateTurtleAction(0, 0,";
_ta = _createturtleaction((int) (0),(float) (0),"SetTurtleVisible_Action");
 //BA.debugLineNum = 621;BA.debugLine="ta.Extra = Array(Visible)";
_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/  = anywheresoftware.b4a.keywords.Common.ArrayToList(new Object[]{(Object)(_visible)});
 //BA.debugLineNum = 622;BA.debugLine="Return AddAction(ta)";
if (true) return _addaction(_ta);
 //BA.debugLineNum = 623;BA.debugLine="End Sub";
return null;
}
public String  _setturtlevisible_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
 //BA.debugLineNum = 625;BA.debugLine="Private Sub SetTurtleVisible_Action (TA As TurtleA";
 //BA.debugLineNum = 626;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 627;BA.debugLine="State.TurtleVisible = TA.Extra.Get(0)";
_state.TurtleVisible /*boolean*/  = BA.ObjectToBoolean(_ta.Extra /*anywheresoftware.b4a.objects.collections.List*/ .Get((int) (0)));
 //BA.debugLineNum = 628;BA.debugLine="TurtleLayer.Visible = State.TurtleVisible";
_turtlelayer.setVisible(_state.TurtleVisible /*boolean*/ );
 //BA.debugLineNum = 629;BA.debugLine="DrawTurtle";
_drawturtle();
 };
 //BA.debugLineNum = 631;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _setx(float _x) throws Exception{
 //BA.debugLineNum = 505;BA.debugLine="Public Sub SetX (x As Float) As B4XTurtle";
 //BA.debugLineNum = 506;BA.debugLine="SetPosition(x, -1)";
_setposition(_x,(float) (-1));
 //BA.debugLineNum = 507;BA.debugLine="Return Me";
if (true) return (b4a.example.b4xturtle)(this);
 //BA.debugLineNum = 508;BA.debugLine="End Sub";
return null;
}
public b4a.example.b4xturtle  _sety(float _y) throws Exception{
 //BA.debugLineNum = 515;BA.debugLine="Public Sub SetY(y As Float) As B4XTurtle";
 //BA.debugLineNum = 516;BA.debugLine="SetPosition(-1, y)";
_setposition((float) (-1),_y);
 //BA.debugLineNum = 517;BA.debugLine="Return Me";
if (true) return (b4a.example.b4xturtle)(this);
 //BA.debugLineNum = 518;BA.debugLine="End Sub";
return null;
}
public b4a.example.b4xturtle  _startpolygon() throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
 //BA.debugLineNum = 882;BA.debugLine="Public Sub StartPolygon As B4XTurtle";
 //BA.debugLineNum = 883;BA.debugLine="Dim ta As TurtleAction = CreateTurtleAction(0, 0,";
_ta = _createturtleaction((int) (0),(float) (0),"StartPolygon_Action");
 //BA.debugLineNum = 884;BA.debugLine="Return AddAction(ta)";
if (true) return _addaction(_ta);
 //BA.debugLineNum = 885;BA.debugLine="End Sub";
return null;
}
public String  _startpolygon_action(b4a.example.b4xturtle._turtleaction _ta,float _stage) throws Exception{
 //BA.debugLineNum = 887;BA.debugLine="Private Sub StartPolygon_Action (TA As TurtleActio";
 //BA.debugLineNum = 888;BA.debugLine="If Stage = 1 Then";
if (_stage==1) { 
 //BA.debugLineNum = 889;BA.debugLine="State.TrackPolygon = True";
_state.TrackPolygon /*boolean*/  = __c.True;
 //BA.debugLineNum = 890;BA.debugLine="If State.PolygonPoints.IsInitialized = False The";
if (_state.PolygonPoints /*anywheresoftware.b4a.objects.collections.List*/ .IsInitialized()==__c.False) { 
_state.PolygonPoints /*anywheresoftware.b4a.objects.collections.List*/ .Initialize();};
 //BA.debugLineNum = 891;BA.debugLine="State.PolygonPoints.Clear";
_state.PolygonPoints /*anywheresoftware.b4a.objects.collections.List*/ .Clear();
 //BA.debugLineNum = 892;BA.debugLine="State.PolygonPoints.Add(Array As Float(UserToCan";
_state.PolygonPoints /*anywheresoftware.b4a.objects.collections.List*/ .Add((Object)(new float[]{_usertocanvas(_state.UserX /*float*/ ),_usertocanvas(_state.UserY /*float*/ )}));
 };
 //BA.debugLineNum = 894;BA.debugLine="End Sub";
return "";
}
public b4a.example.b4xturtle  _stop() throws Exception{
 //BA.debugLineNum = 705;BA.debugLine="Public Sub Stop As B4XTurtle";
 //BA.debugLineNum = 706;BA.debugLine="Queue.Clear";
_queue.Clear();
 //BA.debugLineNum = 707;BA.debugLine="Return Me";
if (true) return (b4a.example.b4xturtle)(this);
 //BA.debugLineNum = 708;BA.debugLine="End Sub";
return null;
}
public b4a.example.b4xturtle  _turnleft(float _degrees) throws Exception{
 //BA.debugLineNum = 459;BA.debugLine="Public Sub TurnLeft (Degrees As Float) As B4XTurtl";
 //BA.debugLineNum = 460;BA.debugLine="Return TurnRight(-Degrees)";
if (true) return _turnright((float) (-_degrees));
 //BA.debugLineNum = 461;BA.debugLine="End Sub";
return null;
}
public b4a.example.b4xturtle  _turnright(float _degrees) throws Exception{
 //BA.debugLineNum = 454;BA.debugLine="Public Sub TurnRight (Degrees As Float) As B4XTurt";
 //BA.debugLineNum = 455;BA.debugLine="Return AddAction(CreateTurtleAction(Abs(Degrees)";
if (true) return _addaction(_createturtleaction((int) (__c.Abs(_degrees)/(double)_degreespersecond*1000),_degrees,"Right_Action"));
 //BA.debugLineNum = 456;BA.debugLine="End Sub";
return null;
}
public b4a.example.b4xturtle  _turtlemode() throws Exception{
b4a.example.b4xturtle._turtleaction _ta = null;
 //BA.debugLineNum = 669;BA.debugLine="Public Sub TurtleMode As B4XTurtle";
 //BA.debugLineNum = 670;BA.debugLine="Dim ta As TurtleAction = CreateTurtleAction(0, 0,";
_ta = _createturtleaction((int) (0),(float) (0),"Rabbit_Action");
 //BA.debugLineNum = 671;BA.debugLine="Return AddAction(ta)";
if (true) return _addaction(_ta);
 //BA.debugLineNum = 672;BA.debugLine="End Sub";
return null;
}
public float  _usertocanvas(float _x) throws Exception{
 //BA.debugLineNum = 748;BA.debugLine="Private Sub UserToCanvas (X As Float) As Float";
 //BA.debugLineNum = 749;BA.debugLine="Return X * mDPIScale";
if (true) return (float) (_x*_mdpiscale);
 //BA.debugLineNum = 750;BA.debugLine="End Sub";
return 0f;
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
if (BA.fastSubCompare(sub, "STOP"))
	return _stop();
return BA.SubDelegator.SubNotFound;
}
}
