package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class scorelabel extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.example.scorelabel");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.example.scorelabel.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public String _meventname = "";
public Object _mcallback = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _mbase = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _xlbl = null;
public int _currentvalue = 0;
public int _tempvalue = 0;
public String _text = "";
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
public String  _base_resize(double _width,double _height) throws Exception{
 //BA.debugLineNum = 35;BA.debugLine="Private Sub Base_Resize (Width As Double, Height A";
 //BA.debugLineNum = 36;BA.debugLine="xlbl.SetLayoutAnimated(0, 0, 0, Width, Height)";
_xlbl.SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) (_width),(int) (_height));
 //BA.debugLineNum = 37;BA.debugLine="End Sub";
return "";
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 2;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 3;BA.debugLine="Private mEventName As String 'ignore";
_meventname = "";
 //BA.debugLineNum = 4;BA.debugLine="Private mCallBack As Object 'ignore";
_mcallback = new Object();
 //BA.debugLineNum = 5;BA.debugLine="Private mBase As B4XView 'ignore";
_mbase = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 6;BA.debugLine="Private xui As XUI 'ignore";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 7;BA.debugLine="Private xlbl As B4XView";
_xlbl = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 8;BA.debugLine="Private currentValue As Int";
_currentvalue = 0;
 //BA.debugLineNum = 9;BA.debugLine="Private tempValue As Int";
_tempvalue = 0;
 //BA.debugLineNum = 10;BA.debugLine="Public Text As String = \"Score: \"";
_text = "Score: ";
 //BA.debugLineNum = 12;BA.debugLine="End Sub";
return "";
}
public String  _designercreateview(Object _base,anywheresoftware.b4a.objects.LabelWrapper _lbl,anywheresoftware.b4a.objects.collections.Map _props) throws Exception{
 //BA.debugLineNum = 20;BA.debugLine="Public Sub DesignerCreateView (Base As Object, Lbl";
 //BA.debugLineNum = 21;BA.debugLine="mBase = Base";
_mbase = (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_base));
 //BA.debugLineNum = 22;BA.debugLine="xlbl = Lbl";
_xlbl = (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_lbl.getObject()));
 //BA.debugLineNum = 24;BA.debugLine="xlbl.SetTextAlignment(\"CENTER\", \"LEFT\")";
_xlbl.SetTextAlignment("CENTER","LEFT");
 //BA.debugLineNum = 25;BA.debugLine="mBase.AddView(xlbl, 0, 0, 0, 0)";
_mbase.AddView((android.view.View)(_xlbl.getObject()),(int) (0),(int) (0),(int) (0),(int) (0));
 //BA.debugLineNum = 26;BA.debugLine="Base_Resize(mBase.Width, mBase.Height)";
_base_resize(_mbase.getWidth(),_mbase.getHeight());
 //BA.debugLineNum = 27;BA.debugLine="setValue(0)";
_setvalue((int) (0));
 //BA.debugLineNum = 29;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.B4XViewWrapper  _getbase() throws Exception{
 //BA.debugLineNum = 31;BA.debugLine="Public Sub getBase As B4XView";
 //BA.debugLineNum = 32;BA.debugLine="Return mBase";
if (true) return _mbase;
 //BA.debugLineNum = 33;BA.debugLine="End Sub";
return null;
}
public int  _getvalue() throws Exception{
 //BA.debugLineNum = 43;BA.debugLine="Public Sub getValue As Int";
 //BA.debugLineNum = 44;BA.debugLine="Return currentValue";
if (true) return _currentvalue;
 //BA.debugLineNum = 45;BA.debugLine="End Sub";
return 0;
}
public String  _increasescore(int _delta) throws Exception{
 //BA.debugLineNum = 47;BA.debugLine="Public Sub IncreaseScore (Delta As Int)";
 //BA.debugLineNum = 48;BA.debugLine="setValue(currentValue + Delta)";
_setvalue((int) (_currentvalue+_delta));
 //BA.debugLineNum = 49;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba,Object _callback,String _eventname) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 14;BA.debugLine="Public Sub Initialize (Callback As Object, EventNa";
 //BA.debugLineNum = 15;BA.debugLine="mEventName = EventName";
_meventname = _eventname;
 //BA.debugLineNum = 16;BA.debugLine="mCallBack = Callback";
_mcallback = _callback;
 //BA.debugLineNum = 17;BA.debugLine="End Sub";
return "";
}
public String  _setvalue(int _newvalue) throws Exception{
 //BA.debugLineNum = 39;BA.debugLine="Public Sub setValue(NewValue As Int)";
 //BA.debugLineNum = 40;BA.debugLine="currentValue = NewValue";
_currentvalue = _newvalue;
 //BA.debugLineNum = 41;BA.debugLine="End Sub";
return "";
}
public String  _setvaluenow(int _score) throws Exception{
 //BA.debugLineNum = 51;BA.debugLine="Public Sub SetValueNow (score As Int)";
 //BA.debugLineNum = 52;BA.debugLine="currentValue = score";
_currentvalue = _score;
 //BA.debugLineNum = 53;BA.debugLine="tempValue = score";
_tempvalue = _score;
 //BA.debugLineNum = 54;BA.debugLine="xlbl.Text = $\"${Text}$1.0{score}\"$";
_xlbl.setText(BA.ObjectToCharSequence((""+__c.SmartStringFormatter("",(Object)(_text))+""+__c.SmartStringFormatter("1.0",(Object)(_score))+"")));
 //BA.debugLineNum = 55;BA.debugLine="End Sub";
return "";
}
public String  _tick() throws Exception{
int _dx = 0;
 //BA.debugLineNum = 57;BA.debugLine="Public Sub Tick";
 //BA.debugLineNum = 58;BA.debugLine="Dim dx As Int = currentValue - tempValue";
_dx = (int) (_currentvalue-_tempvalue);
 //BA.debugLineNum = 59;BA.debugLine="If dx <> 0 Then";
if (_dx!=0) { 
 //BA.debugLineNum = 60;BA.debugLine="tempValue = tempValue + Ceil(dx / 5)";
_tempvalue = (int) (_tempvalue+__c.Ceil(_dx/(double)5));
 };
 //BA.debugLineNum = 62;BA.debugLine="xlbl.Text = $\"${Text}$1.0{tempValue}\"$";
_xlbl.setText(BA.ObjectToCharSequence((""+__c.SmartStringFormatter("",(Object)(_text))+""+__c.SmartStringFormatter("1.0",(Object)(_tempvalue))+"")));
 //BA.debugLineNum = 63;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
if (BA.fastSubCompare(sub, "TICK"))
	return _tick();
return BA.SubDelegator.SubNotFound;
}
}
