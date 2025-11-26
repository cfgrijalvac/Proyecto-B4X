package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class x2multitouch extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.example.x2multitouch");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.example.x2multitouch.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public b4a.example.b4xset _keys = null;
public anywheresoftware.b4a.objects.collections.Map _viewsfingers = null;
public anywheresoftware.b4a.agraham.gestures.Gestures _gd = null;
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
public static class _x2touch{
public boolean IsInitialized;
public float X;
public float Y;
public float DownX;
public float DownY;
public boolean Handled;
public boolean FingerUp;
public int EventCounter;
public Object PointerId;
public void Initialize() {
IsInitialized = true;
X = 0f;
Y = 0f;
DownX = 0f;
DownY = 0f;
Handled = false;
FingerUp = false;
EventCounter = 0;
PointerId = new Object();
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public String  _b4idelegatemultitouchevent(anywheresoftware.b4a.objects.B4XViewWrapper _pnl,int _action,Object _data) throws Exception{
 //BA.debugLineNum = 77;BA.debugLine="Public Sub B4iDelegateMultitouchEvent(pnl As B4XVi";
 //BA.debugLineNum = 99;BA.debugLine="End Sub";
return "";
}
public String  _b4jdelegatetouchevent(anywheresoftware.b4a.objects.B4XViewWrapper _pnl,int _action,float _x,float _y) throws Exception{
 //BA.debugLineNum = 106;BA.debugLine="Public Sub B4JDelegateTouchEvent (pnl As B4XView,";
 //BA.debugLineNum = 125;BA.debugLine="End Sub";
return "";
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 2;BA.debugLine="Type X2Touch (X As Float, Y As Float, DownX As Fl";
;
 //BA.debugLineNum = 3;BA.debugLine="Public Keys As B4XSet";
_keys = new b4a.example.b4xset();
 //BA.debugLineNum = 4;BA.debugLine="Private ViewsFingers As Map";
_viewsfingers = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 8;BA.debugLine="Private gd As Gestures";
_gd = new anywheresoftware.b4a.agraham.gestures.Gestures();
 //BA.debugLineNum = 12;BA.debugLine="End Sub";
return "";
}
public b4a.example.x2multitouch._x2touch  _createx2touch(float _x,float _y,Object _pid) throws Exception{
b4a.example.x2multitouch._x2touch _t1 = null;
 //BA.debugLineNum = 165;BA.debugLine="Private Sub CreateX2Touch (X As Float, Y As Float,";
 //BA.debugLineNum = 166;BA.debugLine="Dim t1 As X2Touch";
_t1 = new b4a.example.x2multitouch._x2touch();
 //BA.debugLineNum = 167;BA.debugLine="t1.Initialize";
_t1.Initialize();
 //BA.debugLineNum = 168;BA.debugLine="t1.X = X";
_t1.X /*float*/  = _x;
 //BA.debugLineNum = 169;BA.debugLine="t1.Y = Y";
_t1.Y /*float*/  = _y;
 //BA.debugLineNum = 170;BA.debugLine="t1.DownX = X";
_t1.DownX /*float*/  = _x;
 //BA.debugLineNum = 171;BA.debugLine="t1.DownY = y";
_t1.DownY /*float*/  = _y;
 //BA.debugLineNum = 172;BA.debugLine="t1.PointerId = pid";
_t1.PointerId /*Object*/  = _pid;
 //BA.debugLineNum = 173;BA.debugLine="t1.EventCounter = -1";
_t1.EventCounter /*int*/  = (int) (-1);
 //BA.debugLineNum = 174;BA.debugLine="Return t1";
if (true) return _t1;
 //BA.debugLineNum = 175;BA.debugLine="End Sub";
return null;
}
public boolean  _gestures_touch(Object _view,int _pointerid,int _action,float _x,float _y) throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _pnl = null;
anywheresoftware.b4a.objects.collections.Map _fingers = null;
String _newpointerid = "";
b4a.example.x2multitouch._x2touch _touch = null;
int _id = 0;
 //BA.debugLineNum = 139;BA.debugLine="Private Sub Gestures_Touch(View As Object, Pointer";
 //BA.debugLineNum = 140;BA.debugLine="Dim pnl As B4XView = Sender";
_pnl = new anywheresoftware.b4a.objects.B4XViewWrapper();
_pnl = (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(__c.Sender(ba)));
 //BA.debugLineNum = 141;BA.debugLine="If ViewsFingers.ContainsKey(pnl) = False Then";
if (_viewsfingers.ContainsKey((Object)(_pnl.getObject()))==__c.False) { 
 //BA.debugLineNum = 142;BA.debugLine="ViewsFingers.Put(pnl, CreateMap())";
_viewsfingers.Put((Object)(_pnl.getObject()),(Object)(__c.createMap(new Object[] {}).getObject()));
 };
 //BA.debugLineNum = 144;BA.debugLine="Dim fingers As Map = ViewsFingers.Get(pnl)";
_fingers = new anywheresoftware.b4a.objects.collections.Map();
_fingers = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_viewsfingers.Get((Object)(_pnl.getObject()))));
 //BA.debugLineNum = 145;BA.debugLine="Select Action";
switch (BA.switchObjectToInt(_action,_gd.ACTION_DOWN,_gd.ACTION_POINTER_DOWN,_gd.ACTION_POINTER_UP,_gd.ACTION_UP)) {
case 0: 
case 1: {
 //BA.debugLineNum = 148;BA.debugLine="NewPointerId = PointerID";
_newpointerid = BA.NumberToString(_pointerid);
 //BA.debugLineNum = 149;BA.debugLine="fingers.Put(PointerID, CreateX2Touch(X, Y, Poin";
_fingers.Put((Object)(_pointerid),(Object)(_createx2touch(_x,_y,(Object)(_pointerid))));
 break; }
case 2: 
case 3: {
 //BA.debugLineNum = 151;BA.debugLine="If fingers.ContainsKey(PointerID) Then";
if (_fingers.ContainsKey((Object)(_pointerid))) { 
 //BA.debugLineNum = 152;BA.debugLine="Dim touch As X2Touch = fingers.Get(PointerID)";
_touch = (b4a.example.x2multitouch._x2touch)(_fingers.Get((Object)(_pointerid)));
 //BA.debugLineNum = 153;BA.debugLine="touch.FingerUp = True";
_touch.FingerUp /*boolean*/  = __c.True;
 };
 break; }
}
;
 //BA.debugLineNum = 156;BA.debugLine="For Each id As Int In fingers.Keys";
{
final anywheresoftware.b4a.BA.IterableList group16 = _fingers.Keys();
final int groupLen16 = group16.getSize()
;int index16 = 0;
;
for (; index16 < groupLen16;index16++){
_id = (int)(BA.ObjectToNumber(group16.Get(index16)));
 //BA.debugLineNum = 157;BA.debugLine="Dim touch As X2Touch = fingers.Get(id)";
_touch = (b4a.example.x2multitouch._x2touch)(_fingers.Get((Object)(_id)));
 //BA.debugLineNum = 158;BA.debugLine="touch.X = gd.GetX(id)";
_touch.X /*float*/  = _gd.GetX(_id);
 //BA.debugLineNum = 159;BA.debugLine="touch.Y = gd.GetY(id)";
_touch.Y /*float*/  = _gd.GetY(_id);
 }
};
 //BA.debugLineNum = 161;BA.debugLine="Return True";
if (true) return __c.True;
 //BA.debugLineNum = 162;BA.debugLine="End Sub";
return false;
}
public b4a.example.x2multitouch._x2touch  _getsingletouch(anywheresoftware.b4a.objects.B4XViewWrapper _panel) throws Exception{
anywheresoftware.b4a.objects.collections.List _t = null;
b4a.example.x2multitouch._x2touch _touch = null;
 //BA.debugLineNum = 64;BA.debugLine="Public Sub GetSingleTouch(Panel As B4XView) As X2T";
 //BA.debugLineNum = 65;BA.debugLine="Dim t As List = GetTouches(Panel)";
_t = new anywheresoftware.b4a.objects.collections.List();
_t = _gettouches(_panel);
 //BA.debugLineNum = 66;BA.debugLine="If t.Size > 0 Then Return t.Get(0)";
if (_t.getSize()>0) { 
if (true) return (b4a.example.x2multitouch._x2touch)(_t.Get((int) (0)));};
 //BA.debugLineNum = 67;BA.debugLine="Dim touch As X2Touch";
_touch = new b4a.example.x2multitouch._x2touch();
 //BA.debugLineNum = 68;BA.debugLine="Return touch";
if (true) return _touch;
 //BA.debugLineNum = 69;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.collections.List  _gettouches(anywheresoftware.b4a.objects.B4XViewWrapper _panel) throws Exception{
anywheresoftware.b4a.objects.collections.List _res = null;
anywheresoftware.b4a.objects.collections.Map _fingers = null;
b4a.example.x2multitouch._x2touch _touch = null;
 //BA.debugLineNum = 47;BA.debugLine="Public Sub GetTouches (Panel As B4XView) As List";
 //BA.debugLineNum = 48;BA.debugLine="Dim Res As List";
_res = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 49;BA.debugLine="Res.Initialize";
_res.Initialize();
 //BA.debugLineNum = 50;BA.debugLine="If ViewsFingers.ContainsKey(Panel) = False Then";
if (_viewsfingers.ContainsKey((Object)(_panel.getObject()))==__c.False) { 
 //BA.debugLineNum = 51;BA.debugLine="Return Res";
if (true) return _res;
 };
 //BA.debugLineNum = 53;BA.debugLine="Dim fingers As Map = ViewsFingers.Get(Panel)";
_fingers = new anywheresoftware.b4a.objects.collections.Map();
_fingers = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_viewsfingers.Get((Object)(_panel.getObject()))));
 //BA.debugLineNum = 54;BA.debugLine="For Each touch As X2Touch In fingers.Values";
{
final anywheresoftware.b4a.BA.IterableList group7 = _fingers.Values();
final int groupLen7 = group7.getSize()
;int index7 = 0;
;
for (; index7 < groupLen7;index7++){
_touch = (b4a.example.x2multitouch._x2touch)(group7.Get(index7));
 //BA.debugLineNum = 55;BA.debugLine="Res.Add(touch)";
_res.Add((Object)(_touch));
 }
};
 //BA.debugLineNum = 57;BA.debugLine="For Each touch As X2Touch In Res";
{
final anywheresoftware.b4a.BA.IterableList group10 = _res;
final int groupLen10 = group10.getSize()
;int index10 = 0;
;
for (; index10 < groupLen10;index10++){
_touch = (b4a.example.x2multitouch._x2touch)(group10.Get(index10));
 //BA.debugLineNum = 58;BA.debugLine="If touch.FingerUp Then fingers.Remove(touch.Poin";
if (_touch.FingerUp /*boolean*/ ) { 
_fingers.Remove(_touch.PointerId /*Object*/ );};
 //BA.debugLineNum = 59;BA.debugLine="touch.EventCounter = touch.EventCounter + 1";
_touch.EventCounter /*int*/  = (int) (_touch.EventCounter /*int*/ +1);
 }
};
 //BA.debugLineNum = 61;BA.debugLine="Return Res";
if (true) return _res;
 //BA.debugLineNum = 62;BA.debugLine="End Sub";
return null;
}
public String  _initialize(anywheresoftware.b4a.BA _ba,Object _page,anywheresoftware.b4a.objects.collections.List _touchpanels) throws Exception{
innerInitialize(_ba);
anywheresoftware.b4a.objects.B4XViewWrapper _v = null;
 //BA.debugLineNum = 17;BA.debugLine="Public Sub Initialize (Page As Object, TouchPanels";
 //BA.debugLineNum = 18;BA.debugLine="Keys.Initialize";
_keys._initialize /*String*/ (ba);
 //BA.debugLineNum = 19;BA.debugLine="ViewsFingers.Initialize";
_viewsfingers.Initialize();
 //BA.debugLineNum = 21;BA.debugLine="If TouchPanels.IsInitialized Then";
if (_touchpanels.IsInitialized()) { 
 //BA.debugLineNum = 22;BA.debugLine="For Each v As B4XView In TouchPanels";
_v = new anywheresoftware.b4a.objects.B4XViewWrapper();
{
final anywheresoftware.b4a.BA.IterableList group4 = _touchpanels;
final int groupLen4 = group4.getSize()
;int index4 = 0;
;
for (; index4 < groupLen4;index4++){
_v = (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(group4.Get(index4)));
 //BA.debugLineNum = 23;BA.debugLine="gd.SetOnTouchListener(v, \"Gestures_Touch\")";
_gd.SetOnTouchListener(ba,(android.view.View)(_v.getObject()),"Gestures_Touch");
 }
};
 };
 //BA.debugLineNum = 37;BA.debugLine="End Sub";
return "";
}
public String  _resetstate() throws Exception{
 //BA.debugLineNum = 40;BA.debugLine="Public Sub ResetState";
 //BA.debugLineNum = 41;BA.debugLine="Keys.Clear";
_keys._clear /*String*/ ();
 //BA.debugLineNum = 42;BA.debugLine="ViewsFingers.Clear";
_viewsfingers.Clear();
 //BA.debugLineNum = 43;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
