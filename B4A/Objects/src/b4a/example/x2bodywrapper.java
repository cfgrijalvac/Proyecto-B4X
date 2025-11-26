package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class x2bodywrapper extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.example.x2bodywrapper");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.example.x2bodywrapper.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.B2Body _body = null;
public anywheresoftware.b4a.objects.B2World _mworld = null;
public Object _target = null;
public b4a.example.game _mgame = null;
public boolean _isdeleted = false;
public b4a.example.x2utils _x2 = null;
public int _currentframe = 0;
public int _minframe = 0;
public int _numberofframes = 0;
public String _mgraphicname = "";
public Object _delegateto = null;
public boolean _isvisible = false;
public float _timetolivems = 0f;
public int _switchframeintervalms = 0;
public int _lastswitchframetime = 0;
public String _name = "";
public boolean _destroyifinvisible = false;
public int _debugdrawcolor = 0;
public int _starttime = 0;
public boolean _drawlast = false;
public boolean _drawfirst = false;
public boolean _fliphorizontal = false;
public boolean _flipvertical = false;
public int _id = 0;
public boolean _tickifinvisible = false;
public Object _tag = null;
public anywheresoftware.b4a.objects.collections.Map _templatecustomproperties = null;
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
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 2;BA.debugLine="Public Body As B2Body";
_body = new anywheresoftware.b4a.objects.B2Body();
 //BA.debugLineNum = 3;BA.debugLine="Public mWorld As B2World";
_mworld = new anywheresoftware.b4a.objects.B2World();
 //BA.debugLineNum = 4;BA.debugLine="Public Target As Object";
_target = new Object();
 //BA.debugLineNum = 5;BA.debugLine="Public mGame As Game";
_mgame = new b4a.example.game();
 //BA.debugLineNum = 6;BA.debugLine="Public IsDeleted As Boolean";
_isdeleted = false;
 //BA.debugLineNum = 7;BA.debugLine="Public X2 As X2Utils";
_x2 = new b4a.example.x2utils();
 //BA.debugLineNum = 8;BA.debugLine="Public CurrentFrame As Int";
_currentframe = 0;
 //BA.debugLineNum = 9;BA.debugLine="Public MinFrame As Int";
_minframe = 0;
 //BA.debugLineNum = 10;BA.debugLine="Public NumberOfFrames As Int";
_numberofframes = 0;
 //BA.debugLineNum = 11;BA.debugLine="Private mGraphicName As String";
_mgraphicname = "";
 //BA.debugLineNum = 12;BA.debugLine="Public DelegateTo As Object";
_delegateto = new Object();
 //BA.debugLineNum = 13;BA.debugLine="Public IsVisible As Boolean";
_isvisible = false;
 //BA.debugLineNum = 14;BA.debugLine="Public TimeToLiveMs As Float";
_timetolivems = 0f;
 //BA.debugLineNum = 15;BA.debugLine="Public SwitchFrameIntervalMs As Int";
_switchframeintervalms = 0;
 //BA.debugLineNum = 16;BA.debugLine="Public LastSwitchFrameTime As Int";
_lastswitchframetime = 0;
 //BA.debugLineNum = 17;BA.debugLine="Public Name As String";
_name = "";
 //BA.debugLineNum = 18;BA.debugLine="Public DestroyIfInvisible As Boolean = True";
_destroyifinvisible = __c.True;
 //BA.debugLineNum = 19;BA.debugLine="Public DebugDrawColor As Int";
_debugdrawcolor = 0;
 //BA.debugLineNum = 20;BA.debugLine="Public StartTime As Int";
_starttime = 0;
 //BA.debugLineNum = 21;BA.debugLine="Public DrawLast As Boolean";
_drawlast = false;
 //BA.debugLineNum = 22;BA.debugLine="Public DrawFirst As Boolean";
_drawfirst = false;
 //BA.debugLineNum = 23;BA.debugLine="Public FlipHorizontal As Boolean";
_fliphorizontal = false;
 //BA.debugLineNum = 24;BA.debugLine="Public FlipVertical As Boolean";
_flipvertical = false;
 //BA.debugLineNum = 25;BA.debugLine="Public Id As Int";
_id = 0;
 //BA.debugLineNum = 26;BA.debugLine="Public TickIfInvisible As Boolean";
_tickifinvisible = false;
 //BA.debugLineNum = 27;BA.debugLine="Public Tag As Object";
_tag = new Object();
 //BA.debugLineNum = 30;BA.debugLine="Public TemplateCustomProperties As Map";
_templatecustomproperties = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 31;BA.debugLine="End Sub";
return "";
}
public b4a.example.bitmapcreator._drawtask  _createdrawtaskbasedoncache() throws Exception{
anywheresoftware.b4a.objects.B2Vec2 _position = null;
 //BA.debugLineNum = 122;BA.debugLine="Public Sub CreateDrawTaskBasedOnCache As DrawTask";
 //BA.debugLineNum = 123;BA.debugLine="Dim position As B2Vec2 = X2.WorldPointToMainBC(Bo";
_position = _x2._worldpointtomainbc /*anywheresoftware.b4a.objects.B2Vec2*/ (_body.getPosition().getX(),_body.getPosition().getY());
 //BA.debugLineNum = 124;BA.debugLine="Return X2.GraphicCache.GetDrawTask(mGraphicName,";
if (true) return _x2._graphiccache /*b4a.example.x2spritegraphiccache*/ ._getdrawtask /*b4a.example.bitmapcreator._drawtask*/ (_mgraphicname,_currentframe,_x2._b2angletodegrees /*int*/ (_body.getAngle()),_fliphorizontal,_flipvertical,(int) (_position.getX()),(int) (_position.getY()));
 //BA.debugLineNum = 125;BA.debugLine="End Sub";
return null;
}
public String  _delete(b4a.example.x2utils._x2gamestep _gs) throws Exception{
 //BA.debugLineNum = 58;BA.debugLine="Public Sub Delete (GS As X2GameStep)";
 //BA.debugLineNum = 59;BA.debugLine="If IsDeleted Then Return";
if (_isdeleted) { 
if (true) return "";};
 //BA.debugLineNum = 61;BA.debugLine="Log($\"Deleting body: ${Name}, ${Id}\"$)";
__c.LogImpl("952887555",("Deleting body: "+__c.SmartStringFormatter("",(Object)(_name))+", "+__c.SmartStringFormatter("",(Object)(_id))+""),0);
 //BA.debugLineNum = 63;BA.debugLine="IsDeleted = True";
_isdeleted = __c.True;
 //BA.debugLineNum = 64;BA.debugLine="GS.BodiesToDelete.Add(Body)";
_gs.BodiesToDelete /*anywheresoftware.b4a.objects.collections.List*/ .Add((Object)(_body));
 //BA.debugLineNum = 65;BA.debugLine="If mGraphicName.StartsWith(X2.GraphicCache.TempPr";
if (_mgraphicname.startsWith(_x2._graphiccache /*b4a.example.x2spritegraphiccache*/ ._tempprefix /*String*/ )) { 
 //BA.debugLineNum = 66;BA.debugLine="X2.GraphicCache.RemoveGraphics(mGraphicName)";
_x2._graphiccache /*b4a.example.x2spritegraphiccache*/ ._removegraphics /*String*/ (_mgraphicname);
 };
 //BA.debugLineNum = 68;BA.debugLine="End Sub";
return "";
}
public int  _getcurrenttime(b4a.example.x2utils._x2gamestep _gs) throws Exception{
 //BA.debugLineNum = 79;BA.debugLine="Public Sub GetCurrentTime (gs As X2GameStep) As In";
 //BA.debugLineNum = 80;BA.debugLine="Return gs.GameTimeMs - StartTime";
if (true) return (int) (_gs.GameTimeMs /*int*/ -_starttime);
 //BA.debugLineNum = 81;BA.debugLine="End Sub";
return 0;
}
public String  _getgraphicname() throws Exception{
 //BA.debugLineNum = 110;BA.debugLine="Public Sub getGraphicName As String";
 //BA.debugLineNum = 111;BA.debugLine="Return mGraphicName";
if (true) return _mgraphicname;
 //BA.debugLineNum = 112;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba,b4a.example.game _vgame,Object _delegate,String _vname) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 33;BA.debugLine="Public Sub Initialize  (vGame As Game, Delegate As";
 //BA.debugLineNum = 34;BA.debugLine="DelegateTo = Delegate";
_delegateto = _delegate;
 //BA.debugLineNum = 35;BA.debugLine="mGame = vGame";
_mgame = _vgame;
 //BA.debugLineNum = 36;BA.debugLine="X2 = mGame.X2";
_x2 = _mgame._x2 /*b4a.example.x2utils*/ ;
 //BA.debugLineNum = 37;BA.debugLine="mWorld = X2.mWorld";
_mworld = _x2._mworld /*anywheresoftware.b4a.objects.B2World*/ ;
 //BA.debugLineNum = 38;BA.debugLine="Name = vName";
_name = _vname;
 //BA.debugLineNum = 39;BA.debugLine="StartTime = X2.gs.GameTimeMs";
_starttime = _x2._gs /*b4a.example.x2utils._x2gamestep*/ .GameTimeMs /*int*/ ;
 //BA.debugLineNum = 40;BA.debugLine="LastSwitchFrameTime = StartTime";
_lastswitchframetime = _starttime;
 //BA.debugLineNum = 41;BA.debugLine="End Sub";
return "";
}
public String  _setbody(anywheresoftware.b4a.objects.B2Body _vbody) throws Exception{
 //BA.debugLineNum = 71;BA.debugLine="Public Sub SetBody (vBody As B2Body)";
 //BA.debugLineNum = 72;BA.debugLine="Body = vBody";
_body = _vbody;
 //BA.debugLineNum = 73;BA.debugLine="If vBody <> Null Then";
if (_vbody!= null) { 
 //BA.debugLineNum = 74;BA.debugLine="vBody.Tag = Me";
_vbody.setTag(this);
 };
 //BA.debugLineNum = 76;BA.debugLine="End Sub";
return "";
}
public String  _setgraphicname(String _s) throws Exception{
 //BA.debugLineNum = 114;BA.debugLine="Public Sub setGraphicName (s As String)";
 //BA.debugLineNum = 115;BA.debugLine="If mGraphicName = s Then Return";
if ((_mgraphicname).equals(_s)) { 
if (true) return "";};
 //BA.debugLineNum = 116;BA.debugLine="mGraphicName = s";
_mgraphicname = _s;
 //BA.debugLineNum = 117;BA.debugLine="NumberOfFrames = X2.GraphicCache.GetGraphicsCount";
_numberofframes = _x2._graphiccache /*b4a.example.x2spritegraphiccache*/ ._getgraphicscount /*int*/ (_mgraphicname);
 //BA.debugLineNum = 118;BA.debugLine="If CurrentFrame >= NumberOfFrames Then CurrentFra";
if (_currentframe>=_numberofframes) { 
_currentframe = _minframe;};
 //BA.debugLineNum = 119;BA.debugLine="End Sub";
return "";
}
public String  _switchframeifneeded(b4a.example.x2utils._x2gamestep _gs) throws Exception{
 //BA.debugLineNum = 100;BA.debugLine="Public Sub SwitchFrameIfNeeded (GS As X2GameStep)";
 //BA.debugLineNum = 101;BA.debugLine="If (GS.GameTimeMs - LastSwitchFrameTime) >= Switc";
if ((_gs.GameTimeMs /*int*/ -_lastswitchframetime)>=_switchframeintervalms) { 
 //BA.debugLineNum = 102;BA.debugLine="LastSwitchFrameTime = GS.GameTimeMs";
_lastswitchframetime = _gs.GameTimeMs /*int*/ ;
 //BA.debugLineNum = 103;BA.debugLine="CurrentFrame = CurrentFrame + 1";
_currentframe = (int) (_currentframe+1);
 //BA.debugLineNum = 104;BA.debugLine="If CurrentFrame >= NumberOfFrames Then CurrentFr";
if (_currentframe>=_numberofframes) { 
_currentframe = _minframe;};
 };
 //BA.debugLineNum = 106;BA.debugLine="End Sub";
return "";
}
public String  _tick(b4a.example.x2utils._x2gamestep _gs) throws Exception{
 //BA.debugLineNum = 43;BA.debugLine="Public Sub Tick (GS As X2GameStep)";
 //BA.debugLineNum = 44;BA.debugLine="If IsDeleted Then Return";
if (_isdeleted) { 
if (true) return "";};
 //BA.debugLineNum = 45;BA.debugLine="If DelegateTo <> Null Then";
if (_delegateto!= null) { 
 //BA.debugLineNum = 46;BA.debugLine="CallSub2(DelegateTo, \"Tick\", GS)";
__c.CallSubNew2(ba,_delegateto,"Tick",(Object)(_gs));
 }else {
 //BA.debugLineNum = 48;BA.debugLine="If (TimeToLiveMs > 0 And (GS.GameTimeMs - StartT";
if ((_timetolivems>0 && (_gs.GameTimeMs /*int*/ -_starttime)>=_timetolivems) || (_destroyifinvisible && _isvisible==__c.False)) { 
 //BA.debugLineNum = 50;BA.debugLine="Delete(GS)";
_delete(_gs);
 //BA.debugLineNum = 51;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 53;BA.debugLine="If mGraphicName <> \"\" Then UpdateGraphic (GS, Tr";
if ((_mgraphicname).equals("") == false) { 
_updategraphic(_gs,__c.True);};
 };
 //BA.debugLineNum = 55;BA.debugLine="End Sub";
return "";
}
public String  _updategraphic(b4a.example.x2utils._x2gamestep _gs,boolean _increaseframeautomatically) throws Exception{
b4a.example.bitmapcreator._drawtask _dt = null;
 //BA.debugLineNum = 85;BA.debugLine="Public Sub UpdateGraphic (GS As X2GameStep, Increa";
 //BA.debugLineNum = 86;BA.debugLine="If IncreaseFrameAutomatically And SwitchFrameInte";
if (_increaseframeautomatically && _switchframeintervalms>0) { 
_switchframeifneeded(_gs);};
 //BA.debugLineNum = 87;BA.debugLine="If GS.ShouldDraw And IsVisible Then";
if (_gs.ShouldDraw /*boolean*/  && _isvisible) { 
 //BA.debugLineNum = 88;BA.debugLine="Dim dt As DrawTask = CreateDrawTaskBasedOnCache";
_dt = _createdrawtaskbasedoncache();
 //BA.debugLineNum = 89;BA.debugLine="If DrawLast Then";
if (_drawlast) { 
 //BA.debugLineNum = 90;BA.debugLine="X2.LastDrawingTasks.Add(dt)";
_x2._lastdrawingtasks /*anywheresoftware.b4a.objects.collections.List*/ .Add((Object)(_dt));
 }else if(_drawfirst) { 
 //BA.debugLineNum = 92;BA.debugLine="GS.DrawingTasks.InsertAt(1, dt) 'after the tran";
_gs.DrawingTasks /*anywheresoftware.b4a.objects.collections.List*/ .InsertAt((int) (1),(Object)(_dt));
 }else {
 //BA.debugLineNum = 94;BA.debugLine="GS.DrawingTasks.Add(dt)";
_gs.DrawingTasks /*anywheresoftware.b4a.objects.collections.List*/ .Add((Object)(_dt));
 };
 };
 //BA.debugLineNum = 97;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
if (BA.fastSubCompare(sub, "TICK"))
	return _tick((b4a.example.x2utils._x2gamestep) args[0]);
return BA.SubDelegator.SubNotFound;
}
}
