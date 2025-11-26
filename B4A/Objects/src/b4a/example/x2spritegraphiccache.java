package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class x2spritegraphiccache extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.example.x2spritegraphiccache");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.example.x2spritegraphiccache.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public anywheresoftware.b4a.objects.collections.Map _cache = null;
public anywheresoftware.b4a.objects.B4XCanvas[] _cvs = null;
public anywheresoftware.b4a.objects.B4XViewWrapper[] _cvspanel = null;
public b4a.example.bitmapcreator[] _cvsproxy = null;
public int _max_size_for_antialias = 0;
public b4a.example.bitmapcreator _workingspace = null;
public b4a.example.x2utils _x2 = null;
public int _max_size_of_all_compressedbcs = 0;
public int _totalsize = 0;
public anywheresoftware.b4a.objects.B2Transform _transform = null;
public anywheresoftware.b4a.objects.B2Shape.B2PolygonShape _rectshape = null;
public anywheresoftware.b4a.objects.B2AABB _outputaabb = null;
public int _tempid = 0;
public String _tempprefix = "";
public b4a.example.bitmapcreator._internalcompressedbccache _cbccache = null;
public b4a.example.bitmapcreator._internalantialiasingbuffer _aabuffer = null;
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
public static class _x2spritegraphicdata{
public boolean IsInitialized;
public String Name;
public anywheresoftware.b4a.objects.collections.List MapsOfCompressedBCs;
public boolean AntiAlias;
public int AngleInterval;
public anywheresoftware.b4a.objects.collections.List OriginalBCs;
public int SizeOfAllCompressed;
public long LastUsed;
public boolean VerticalSymmetry;
public boolean HorizontalSymmetry;
public void Initialize() {
IsInitialized = true;
Name = "";
MapsOfCompressedBCs = new anywheresoftware.b4a.objects.collections.List();
AntiAlias = false;
AngleInterval = 0;
OriginalBCs = new anywheresoftware.b4a.objects.collections.List();
SizeOfAllCompressed = 0;
LastUsed = 0L;
VerticalSymmetry = false;
HorizontalSymmetry = false;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 2;BA.debugLine="Private xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 3;BA.debugLine="Private cache As Map";
_cache = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 4;BA.debugLine="Type X2SpriteGraphicData (Name As String, MapsOfC";
;
 //BA.debugLineNum = 6;BA.debugLine="Private CVS(6) As B4XCanvas";
_cvs = new anywheresoftware.b4a.objects.B4XCanvas[(int) (6)];
{
int d0 = _cvs.length;
for (int i0 = 0;i0 < d0;i0++) {
_cvs[i0] = new anywheresoftware.b4a.objects.B4XCanvas();
}
}
;
 //BA.debugLineNum = 7;BA.debugLine="Private CVSPanel(6) As B4XView";
_cvspanel = new anywheresoftware.b4a.objects.B4XViewWrapper[(int) (6)];
{
int d0 = _cvspanel.length;
for (int i0 = 0;i0 < d0;i0++) {
_cvspanel[i0] = new anywheresoftware.b4a.objects.B4XViewWrapper();
}
}
;
 //BA.debugLineNum = 8;BA.debugLine="Private CVSProxy(6) As BitmapCreator";
_cvsproxy = new b4a.example.bitmapcreator[(int) (6)];
{
int d0 = _cvsproxy.length;
for (int i0 = 0;i0 < d0;i0++) {
_cvsproxy[i0] = new b4a.example.bitmapcreator();
}
}
;
 //BA.debugLineNum = 9;BA.debugLine="Public MAX_SIZE_FOR_ANTIALIAS As Int = 300";
_max_size_for_antialias = (int) (300);
 //BA.debugLineNum = 10;BA.debugLine="Private WorkingSpace As BitmapCreator";
_workingspace = new b4a.example.bitmapcreator();
 //BA.debugLineNum = 11;BA.debugLine="Private X2 As X2Utils";
_x2 = new b4a.example.x2utils();
 //BA.debugLineNum = 12;BA.debugLine="Private MAX_SIZE_OF_ALL_COMPRESSEDBCS As Int = 30";
_max_size_of_all_compressedbcs = (int) (30*1024*1024);
 //BA.debugLineNum = 13;BA.debugLine="Private TotalSize As Int";
_totalsize = 0;
 //BA.debugLineNum = 14;BA.debugLine="Private Transform As B2Transform";
_transform = new anywheresoftware.b4a.objects.B2Transform();
 //BA.debugLineNum = 15;BA.debugLine="Private RectShape As B2PolygonShape";
_rectshape = new anywheresoftware.b4a.objects.B2Shape.B2PolygonShape();
 //BA.debugLineNum = 16;BA.debugLine="Private OutputAABB As B2AABB";
_outputaabb = new anywheresoftware.b4a.objects.B2AABB();
 //BA.debugLineNum = 17;BA.debugLine="Private TempId As Int";
_tempid = 0;
 //BA.debugLineNum = 18;BA.debugLine="Public Const TempPrefix As String = \"~temp\"";
_tempprefix = "~temp";
 //BA.debugLineNum = 19;BA.debugLine="Public CBCCache As InternalCompressedBCCache";
_cbccache = new b4a.example.bitmapcreator._internalcompressedbccache();
 //BA.debugLineNum = 20;BA.debugLine="Private AABuffer As InternalAntiAliasingBuffer";
_aabuffer = new b4a.example.bitmapcreator._internalantialiasingbuffer();
 //BA.debugLineNum = 21;BA.debugLine="End Sub";
return "";
}
public String  _drawbitmapcreatorflipped(b4a.example.bitmapcreator _bc,b4a.example.bitmapcreator _source,float _srcscalex,float _srcscaley,anywheresoftware.b4a.objects.B4XCanvas.B4XRect _srcrect1,boolean _fliphorizontally,boolean _flipvertically,boolean _flipdiagonally) throws Exception{
int _srcrectwidth = 0;
int _srcrectheight = 0;
float _dx = 0f;
float _dy = 0f;
float _startsrcx = 0f;
int _endsrcx = 0;
float _startsrcy = 0f;
int _endsrcy = 0;
int _targetx = 0;
int _targety = 0;
int _targetystart = 0;
int _targetyend = 0;
int _targetxstart = 0;
int _targetxend = 0;
float _srcx = 0f;
float _srcy = 0f;
int _ssrcx = 0;
int _ssrcy = 0;
int _y = 0;
int _x = 0;
 //BA.debugLineNum = 318;BA.debugLine="Public Sub DrawBitmapCreatorFlipped (bc As BitmapC";
 //BA.debugLineNum = 320;BA.debugLine="Dim SrcRectWidth As Int = SrcRect1.Width";
_srcrectwidth = (int) (_srcrect1.getWidth());
 //BA.debugLineNum = 321;BA.debugLine="Dim SrcRectHeight As Int = SrcRect1.Height";
_srcrectheight = (int) (_srcrect1.getHeight());
 //BA.debugLineNum = 322;BA.debugLine="Dim dx As Float = 1 / SrcScaleX";
_dx = (float) (1/(double)_srcscalex);
 //BA.debugLineNum = 323;BA.debugLine="Dim dy As Float = 1 / SrcScaleY";
_dy = (float) (1/(double)_srcscaley);
 //BA.debugLineNum = 324;BA.debugLine="Dim StartSrcX As Float";
_startsrcx = 0f;
 //BA.debugLineNum = 325;BA.debugLine="Dim EndSrcX As Int";
_endsrcx = 0;
 //BA.debugLineNum = 326;BA.debugLine="Dim StartSrcY As Float";
_startsrcy = 0f;
 //BA.debugLineNum = 327;BA.debugLine="Dim EndSrcY As Int";
_endsrcy = 0;
 //BA.debugLineNum = 328;BA.debugLine="If FlipDiagonally And FlipHorizontally And FlipVe";
if (_flipdiagonally && _fliphorizontally && _flipvertically==__c.False) { 
 //BA.debugLineNum = 329;BA.debugLine="FlipHorizontally = False";
_fliphorizontally = __c.False;
 //BA.debugLineNum = 330;BA.debugLine="FlipVertically = True";
_flipvertically = __c.True;
 }else if(_flipdiagonally && _flipvertically && _fliphorizontally==__c.False) { 
 //BA.debugLineNum = 332;BA.debugLine="FlipHorizontally = True";
_fliphorizontally = __c.True;
 //BA.debugLineNum = 333;BA.debugLine="FlipVertically = False";
_flipvertically = __c.False;
 };
 //BA.debugLineNum = 335;BA.debugLine="If FlipHorizontally Then";
if (_fliphorizontally) { 
 //BA.debugLineNum = 336;BA.debugLine="StartSrcX = SrcRect1.Right - dx";
_startsrcx = (float) (_srcrect1.getRight()-_dx);
 //BA.debugLineNum = 337;BA.debugLine="EndSrcX = SrcRect1.Left";
_endsrcx = (int) (_srcrect1.getLeft());
 //BA.debugLineNum = 338;BA.debugLine="dx = -dx";
_dx = (float) (-_dx);
 }else {
 //BA.debugLineNum = 340;BA.debugLine="EndSrcX = SrcRect1.Right - dx";
_endsrcx = (int) (_srcrect1.getRight()-_dx);
 //BA.debugLineNum = 341;BA.debugLine="StartSrcX = SrcRect1.Left";
_startsrcx = _srcrect1.getLeft();
 };
 //BA.debugLineNum = 343;BA.debugLine="If FlipVertically Then";
if (_flipvertically) { 
 //BA.debugLineNum = 344;BA.debugLine="StartSrcY = SrcRect1.Bottom - dy";
_startsrcy = (float) (_srcrect1.getBottom()-_dy);
 //BA.debugLineNum = 345;BA.debugLine="EndSrcY = SrcRect1.Top";
_endsrcy = (int) (_srcrect1.getTop());
 //BA.debugLineNum = 346;BA.debugLine="dy = -dy";
_dy = (float) (-_dy);
 }else {
 //BA.debugLineNum = 348;BA.debugLine="StartSrcY = SrcRect1.Top";
_startsrcy = _srcrect1.getTop();
 //BA.debugLineNum = 349;BA.debugLine="EndSrcY = SrcRect1.Bottom - dy";
_endsrcy = (int) (_srcrect1.getBottom()-_dy);
 };
 //BA.debugLineNum = 352;BA.debugLine="Dim TargetX As Int = 0";
_targetx = (int) (0);
 //BA.debugLineNum = 353;BA.debugLine="Dim TargetY As Int = 0";
_targety = (int) (0);
 //BA.debugLineNum = 354;BA.debugLine="Dim TargetYStart As Int = TargetY";
_targetystart = _targety;
 //BA.debugLineNum = 355;BA.debugLine="Dim TargetYEnd As Int = Round((TargetY + SrcRectH";
_targetyend = (int) (__c.Round((_targety+_srcrectheight)*_srcscaley)-1);
 //BA.debugLineNum = 356;BA.debugLine="Dim TargetXStart As Int = TargetX";
_targetxstart = _targetx;
 //BA.debugLineNum = 357;BA.debugLine="Dim TargetXEnd As Int = Round((TargetX + SrcRectW";
_targetxend = (int) (__c.Round((_targetx+_srcrectwidth)*_srcscalex)-1);
 //BA.debugLineNum = 362;BA.debugLine="Dim SrcX, SrcY As Float";
_srcx = 0f;
_srcy = 0f;
 //BA.debugLineNum = 363;BA.debugLine="Dim SSrcX, SSrcY As Int";
_ssrcx = 0;
_ssrcy = 0;
 //BA.debugLineNum = 364;BA.debugLine="SrcY = StartSrcY";
_srcy = _startsrcy;
 //BA.debugLineNum = 365;BA.debugLine="If FlipDiagonally Then";
if (_flipdiagonally) { 
 //BA.debugLineNum = 366;BA.debugLine="For y = TargetYStart To TargetYEnd - 1";
{
final int step42 = 1;
final int limit42 = (int) (_targetyend-1);
_y = _targetystart ;
for (;_y <= limit42 ;_y = _y + step42 ) {
 //BA.debugLineNum = 367;BA.debugLine="SrcX = StartSrcX";
_srcx = _startsrcx;
 //BA.debugLineNum = 368;BA.debugLine="SSrcY = SrcY";
_ssrcy = (int) (_srcy);
 //BA.debugLineNum = 369;BA.debugLine="For x = TargetXStart To TargetXEnd - 1";
{
final int step45 = 1;
final int limit45 = (int) (_targetxend-1);
_x = _targetxstart ;
for (;_x <= limit45 ;_x = _x + step45 ) {
 //BA.debugLineNum = 370;BA.debugLine="SSrcX = SrcX";
_ssrcx = (int) (_srcx);
 //BA.debugLineNum = 371;BA.debugLine="bc.CopyPixelIgnoreSemiTransparent(Source, SSrc";
_bc._copypixelignoresemitransparent(_source,_ssrcx,_ssrcy,_y,_x,__c.True);
 //BA.debugLineNum = 372;BA.debugLine="SrcX = SrcX + dx";
_srcx = (float) (_srcx+_dx);
 }
};
 //BA.debugLineNum = 374;BA.debugLine="bc.CopyPixelIgnoreSemiTransparent(Source, EndSr";
_bc._copypixelignoresemitransparent(_source,_endsrcx,_ssrcy,_y,_x,__c.True);
 //BA.debugLineNum = 375;BA.debugLine="SrcY = SrcY + dy";
_srcy = (float) (_srcy+_dy);
 }
};
 //BA.debugLineNum = 377;BA.debugLine="SrcX = StartSrcX";
_srcx = _startsrcx;
 //BA.debugLineNum = 378;BA.debugLine="For x = TargetXStart To TargetXEnd - 1";
{
final int step54 = 1;
final int limit54 = (int) (_targetxend-1);
_x = _targetxstart ;
for (;_x <= limit54 ;_x = _x + step54 ) {
 //BA.debugLineNum = 379;BA.debugLine="SSrcX = SrcX";
_ssrcx = (int) (_srcx);
 //BA.debugLineNum = 380;BA.debugLine="bc.CopyPixelIgnoreSemiTransparent(Source, SSrcX";
_bc._copypixelignoresemitransparent(_source,_ssrcx,_endsrcy,_y,_x,__c.True);
 //BA.debugLineNum = 381;BA.debugLine="SrcX = SrcX + dx";
_srcx = (float) (_srcx+_dx);
 }
};
 //BA.debugLineNum = 383;BA.debugLine="bc.CopyPixelIgnoreSemiTransparent(Source, EndSrc";
_bc._copypixelignoresemitransparent(_source,_endsrcx,_endsrcy,_y,_x,__c.True);
 }else {
 //BA.debugLineNum = 385;BA.debugLine="For y = TargetYStart To TargetYEnd - 1";
{
final int step61 = 1;
final int limit61 = (int) (_targetyend-1);
_y = _targetystart ;
for (;_y <= limit61 ;_y = _y + step61 ) {
 //BA.debugLineNum = 386;BA.debugLine="SrcX = StartSrcX";
_srcx = _startsrcx;
 //BA.debugLineNum = 387;BA.debugLine="SSrcY = SrcY";
_ssrcy = (int) (_srcy);
 //BA.debugLineNum = 388;BA.debugLine="For x = TargetXStart To TargetXEnd - 1";
{
final int step64 = 1;
final int limit64 = (int) (_targetxend-1);
_x = _targetxstart ;
for (;_x <= limit64 ;_x = _x + step64 ) {
 //BA.debugLineNum = 389;BA.debugLine="SSrcX = SrcX";
_ssrcx = (int) (_srcx);
 //BA.debugLineNum = 400;BA.debugLine="bc.CopyPixelIgnoreSemiTransparent(Source, SSrc";
_bc._copypixelignoresemitransparent(_source,_ssrcx,_ssrcy,_x,_y,__c.True);
 //BA.debugLineNum = 402;BA.debugLine="SrcX = SrcX + dx";
_srcx = (float) (_srcx+_dx);
 }
};
 //BA.debugLineNum = 404;BA.debugLine="bc.CopyPixelIgnoreSemiTransparent(Source, EndSr";
_bc._copypixelignoresemitransparent(_source,_endsrcx,_ssrcy,_x,_y,__c.True);
 //BA.debugLineNum = 405;BA.debugLine="SrcY = SrcY + dy";
_srcy = (float) (_srcy+_dy);
 }
};
 //BA.debugLineNum = 407;BA.debugLine="SrcX = StartSrcX";
_srcx = _startsrcx;
 //BA.debugLineNum = 408;BA.debugLine="For x = TargetXStart To TargetXEnd - 1";
{
final int step73 = 1;
final int limit73 = (int) (_targetxend-1);
_x = _targetxstart ;
for (;_x <= limit73 ;_x = _x + step73 ) {
 //BA.debugLineNum = 409;BA.debugLine="SSrcX = SrcX";
_ssrcx = (int) (_srcx);
 //BA.debugLineNum = 410;BA.debugLine="bc.CopyPixelIgnoreSemiTransparent(Source, SSrcX";
_bc._copypixelignoresemitransparent(_source,_ssrcx,_endsrcy,_x,_y,__c.True);
 //BA.debugLineNum = 411;BA.debugLine="SrcX = SrcX + dx";
_srcx = (float) (_srcx+_dx);
 }
};
 //BA.debugLineNum = 413;BA.debugLine="bc.CopyPixelIgnoreSemiTransparent(Source, EndSrc";
_bc._copypixelignoresemitransparent(_source,_endsrcx,_endsrcy,_x,_y,__c.True);
 };
 //BA.debugLineNum = 415;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.B4XCanvas.B4XRect  _findrotatedrect(b4a.example.bitmapcreator _input,int _degrees) throws Exception{
anywheresoftware.b4a.objects.B4XCanvas.B4XRect _r = null;
 //BA.debugLineNum = 306;BA.debugLine="Private Sub FindRotatedRect(Input As BitmapCreator";
 //BA.debugLineNum = 307;BA.debugLine="Transform.Angle = X2.DegreesToB2Angle(Degrees)";
_transform.setAngle(_x2._degreestob2angle /*float*/ (_degrees));
 //BA.debugLineNum = 308;BA.debugLine="RectShape.SetAsBox(Input.mWidth / 2, Input.mHeigh";
_rectshape.SetAsBox((float) (_input._mwidth/(double)2),(float) (_input._mheight/(double)2));
 //BA.debugLineNum = 309;BA.debugLine="RectShape.ComputeAABB(OutputAABB, Transform)";
_rectshape.ComputeAABB(_outputaabb,_transform);
 //BA.debugLineNum = 310;BA.debugLine="Dim r As B4XRect";
_r = new anywheresoftware.b4a.objects.B4XCanvas.B4XRect();
 //BA.debugLineNum = 311;BA.debugLine="r.Initialize(0, 0, Ceil(OutputAABB.TopRight.X - O";
_r.Initialize((float) (0),(float) (0),(float) (__c.Ceil(_outputaabb.getTopRight().getX()-_outputaabb.getBottomLeft().getX())),(float) (__c.Ceil(_outputaabb.getTopRight().getY()-_outputaabb.getBottomLeft().getY())));
 //BA.debugLineNum = 312;BA.debugLine="Return r";
if (true) return _r;
 //BA.debugLineNum = 313;BA.debugLine="End Sub";
return null;
}
public b4a.example.bitmapcreator  _getbitmapcreator(int _size) throws Exception{
 //BA.debugLineNum = 302;BA.debugLine="Public Sub GetBitmapCreator(Size As Int) As Bitmap";
 //BA.debugLineNum = 303;BA.debugLine="Return GetCanvas(Size).TargetView.Tag";
if (true) return (b4a.example.bitmapcreator)(_getcanvas(_size).getTargetView().getTag());
 //BA.debugLineNum = 304;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.B4XCanvas  _getcanvas(int _size) throws Exception{
int _interval = 0;
int _i = 0;
int _maxsize = 0;
anywheresoftware.b4a.objects.ImageViewWrapper _iv = null;
 //BA.debugLineNum = 280;BA.debugLine="Public Sub GetCanvas(Size As Int) As B4XCanvas";
 //BA.debugLineNum = 281;BA.debugLine="Dim interval As Int = MAX_SIZE_FOR_ANTIALIAS / CV";
_interval = (int) (_max_size_for_antialias/(double)_cvspanel.length);
 //BA.debugLineNum = 282;BA.debugLine="Dim i As Int = Min(CVSPanel.Length - 1,  Size / i";
_i = (int) (__c.Min(_cvspanel.length-1,_size/(double)_interval));
 //BA.debugLineNum = 283;BA.debugLine="If CVSPanel(i).IsInitialized = False Then";
if (_cvspanel[_i].IsInitialized()==__c.False) { 
 //BA.debugLineNum = 284;BA.debugLine="Dim MaxSize = (i + 1) * interval As Int";
_maxsize = (int) ((_i+1)*_interval);
 //BA.debugLineNum = 285;BA.debugLine="If xui.IsB4J Then";
if (_xui.getIsB4J()) { 
 //BA.debugLineNum = 286;BA.debugLine="CVSPanel(i) = xui.CreatePanel(\"\")";
_cvspanel[_i] = _xui.CreatePanel(ba,"");
 }else {
 //BA.debugLineNum = 288;BA.debugLine="Dim iv As ImageView";
_iv = new anywheresoftware.b4a.objects.ImageViewWrapper();
 //BA.debugLineNum = 289;BA.debugLine="iv.Initialize(\"\")";
_iv.Initialize(ba,"");
 //BA.debugLineNum = 290;BA.debugLine="CVSPanel(i) = iv";
_cvspanel[_i] = (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_iv.getObject()));
 };
 //BA.debugLineNum = 292;BA.debugLine="CVSPanel(i).SetLayoutAnimated(0, 0, 0, MaxSize *";
_cvspanel[_i].SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) (_maxsize*_x2._bmpsmoothscale /*float*/ ),(int) (_maxsize*_x2._bmpsmoothscale /*float*/ ));
 //BA.debugLineNum = 294;BA.debugLine="CVS(i).Initialize(CVSPanel(i))";
_cvs[_i].Initialize(_cvspanel[_i]);
 //BA.debugLineNum = 295;BA.debugLine="CVSProxy(i).Initialize(MaxSize, MaxSize)";
_cvsproxy[_i]._initialize(ba,_maxsize,_maxsize);
 //BA.debugLineNum = 296;BA.debugLine="CVSPanel(i).Tag = CVSProxy(i)";
_cvspanel[_i].setTag((Object)(_cvsproxy[_i]));
 };
 //BA.debugLineNum = 298;BA.debugLine="Return CVS(i)";
if (true) return _cvs[_i];
 //BA.debugLineNum = 299;BA.debugLine="End Sub";
return null;
}
public b4a.example.bitmapcreator._drawtask  _getdrawtask(String _name,int _index,int _degrees,boolean _fliph,boolean _flipv,int _targetx,int _targety) throws Exception{
b4a.example.bitmapcreator._compressedbc _sprite = null;
b4a.example.bitmapcreator._drawtask _dt = null;
 //BA.debugLineNum = 267;BA.debugLine="Public Sub GetDrawTask (Name As String, Index As I";
 //BA.debugLineNum = 268;BA.debugLine="Dim sprite As CompressedBC = GetGraphic2(Name, In";
_sprite = _getgraphic2(_name,_index,_degrees,_fliph,_flipv);
 //BA.debugLineNum = 269;BA.debugLine="Dim dt As DrawTask = WorkingSpace.CreateDrawTask(";
_dt = _workingspace._createdrawtask((Object)(_sprite),(anywheresoftware.b4a.objects.B4XCanvas.B4XRect)(__c.Null),(int) (0),(int) (0),__c.False);
 //BA.debugLineNum = 270;BA.debugLine="dt.TargetX = TargetX - sprite.mWidth / 2";
_dt.TargetX = (int) (_targetx-_sprite.mWidth/(double)2);
 //BA.debugLineNum = 271;BA.debugLine="dt.TargetY = TargetY - sprite.mHeight / 2";
_dt.TargetY = (int) (_targety-_sprite.mHeight/(double)2);
 //BA.debugLineNum = 272;BA.debugLine="dt.SrcRect = sprite.TargetRect";
_dt.SrcRect = _sprite.TargetRect;
 //BA.debugLineNum = 273;BA.debugLine="dt.IsCompressedSource = True";
_dt.IsCompressedSource = __c.True;
 //BA.debugLineNum = 274;BA.debugLine="Return dt";
if (true) return _dt;
 //BA.debugLineNum = 275;BA.debugLine="End Sub";
return null;
}
public b4a.example.bitmapcreator._compressedbc  _getgraphic(String _name,int _index) throws Exception{
 //BA.debugLineNum = 156;BA.debugLine="Public Sub GetGraphic(Name As String, Index As Int";
 //BA.debugLineNum = 157;BA.debugLine="Return GetGraphic2(Name, Index, 0, False, False)";
if (true) return _getgraphic2(_name,_index,(int) (0),__c.False,__c.False);
 //BA.debugLineNum = 158;BA.debugLine="End Sub";
return null;
}
public b4a.example.bitmapcreator._compressedbc  _getgraphic2(String _name,int _index,int _degrees,boolean _fliphorizontally,boolean _flipvertically) throws Exception{
b4a.example.x2spritegraphiccache._x2spritegraphicdata _data = null;
anywheresoftware.b4a.objects.collections.Map _m = null;
int _delta = 0;
int _key = 0;
b4a.example.bitmapcreator._compressedbc _tempbc = null;
b4a.example.bitmapcreator._compressedbc _nonflippedcbc = null;
int _quarter = 0;
b4a.example.bitmapcreator _originalbc = null;
anywheresoftware.b4a.objects.B4XCanvas.B4XRect _r = null;
b4a.example.bitmapcreator._drawtask _dt = null;
 //BA.debugLineNum = 160;BA.debugLine="Public Sub GetGraphic2(Name As String, Index As In";
 //BA.debugLineNum = 161;BA.debugLine="Dim data As X2SpriteGraphicData = cache.Get(Name.";
_data = (b4a.example.x2spritegraphiccache._x2spritegraphicdata)(_cache.Get((Object)(_name.toLowerCase())));
 //BA.debugLineNum = 162;BA.debugLine="If data = Null Then";
if (_data== null) { 
 //BA.debugLineNum = 163;BA.debugLine="Log($\"Error: graphic not found: ${Name}\"$)";
__c.LogImpl("955836675",("Error: graphic not found: "+__c.SmartStringFormatter("",(Object)(_name))+""),0);
 };
 //BA.debugLineNum = 165;BA.debugLine="data.LastUsed = DateTime.Now";
_data.LastUsed /*long*/  = __c.DateTime.getNow();
 //BA.debugLineNum = 166;BA.debugLine="Dim m As Map = data.MapsOfCompressedBCs.Get(Index";
_m = new anywheresoftware.b4a.objects.collections.Map();
_m = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_data.MapsOfCompressedBCs /*anywheresoftware.b4a.objects.collections.List*/ .Get(_index)));
 //BA.debugLineNum = 167;BA.debugLine="Degrees = Degrees Mod 360";
_degrees = (int) (_degrees%360);
 //BA.debugLineNum = 168;BA.debugLine="If Degrees < 0 Then Degrees = 360 + Degrees";
if (_degrees<0) { 
_degrees = (int) (360+_degrees);};
 //BA.debugLineNum = 169;BA.debugLine="Dim delta As Int = Degrees Mod data.AngleInterval";
_delta = (int) (_degrees%_data.AngleInterval /*int*/ );
 //BA.debugLineNum = 170;BA.debugLine="If delta > data.AngleInterval / 2 Then";
if (_delta>_data.AngleInterval /*int*/ /(double)2) { 
 //BA.debugLineNum = 171;BA.debugLine="Degrees = (Degrees - delta + data.AngleInterval)";
_degrees = (int) ((_degrees-_delta+_data.AngleInterval /*int*/ )%360);
 }else {
 //BA.debugLineNum = 173;BA.debugLine="Degrees = Degrees - delta";
_degrees = (int) (_degrees-_delta);
 };
 //BA.debugLineNum = 175;BA.debugLine="Dim key As Int = Degrees";
_key = _degrees;
 //BA.debugLineNum = 176;BA.debugLine="If FlipHorizontally Then key = key + 1000";
if (_fliphorizontally) { 
_key = (int) (_key+1000);};
 //BA.debugLineNum = 177;BA.debugLine="If FlipVertically Then key = key + 2000";
if (_flipvertically) { 
_key = (int) (_key+2000);};
 //BA.debugLineNum = 178;BA.debugLine="If m.ContainsKey(key) Then Return m.Get(key)";
if (_m.ContainsKey((Object)(_key))) { 
if (true) return (b4a.example.bitmapcreator._compressedbc)(_m.Get((Object)(_key)));};
 //BA.debugLineNum = 180;BA.debugLine="Dim TempBC As CompressedBC";
_tempbc = new b4a.example.bitmapcreator._compressedbc();
 //BA.debugLineNum = 181;BA.debugLine="If FlipHorizontally <> FlipVertically Then";
if (_fliphorizontally!=_flipvertically) { 
 //BA.debugLineNum = 182;BA.debugLine="Dim NonFlippedCbc As CompressedBC = GetGraphic2(";
_nonflippedcbc = _getgraphic2(_name,_index,(int) (-_degrees),__c.False,__c.False);
 //BA.debugLineNum = 183;BA.debugLine="TempBC = WorkingSpace.FlipCompressedBitmap(NonFl";
_tempbc = _workingspace._flipcompressedbitmap(_nonflippedcbc,_fliphorizontally,_flipvertically);
 }else if(_fliphorizontally && _flipvertically) { 
 //BA.debugLineNum = 185;BA.debugLine="TempBC = GetGraphic2(Name, Index, Degrees + 180,";
_tempbc = _getgraphic2(_name,_index,(int) (_degrees+180),__c.False,__c.False);
 }else if(_degrees>90 && (_data.VerticalSymmetry /*boolean*/  || _data.HorizontalSymmetry /*boolean*/ )) { 
 //BA.debugLineNum = 187;BA.debugLine="Dim quarter As Int = Degrees / 90";
_quarter = (int) (_degrees/(double)90);
 //BA.debugLineNum = 188;BA.debugLine="Select quarter";
switch (_quarter) {
case 1: {
 //BA.debugLineNum = 190;BA.debugLine="TempBC = GetGraphic2(Name, Index, 180 - Degree";
_tempbc = _getgraphic2(_name,_index,(int) (180-_degrees),__c.False,__c.False);
 //BA.debugLineNum = 191;BA.debugLine="TempBC = WorkingSpace.FlipCompressedBitmap(Tem";
_tempbc = _workingspace._flipcompressedbitmap(_tempbc,__c.Not(_data.HorizontalSymmetry /*boolean*/ ),_data.HorizontalSymmetry /*boolean*/ );
 break; }
case 2: {
 //BA.debugLineNum = 193;BA.debugLine="TempBC = GetGraphic2(Name, Index, Degrees - 18";
_tempbc = _getgraphic2(_name,_index,(int) (_degrees-180),__c.False,__c.False);
 //BA.debugLineNum = 194;BA.debugLine="TempBC = WorkingSpace.FlipCompressedBitmap(Tem";
_tempbc = _workingspace._flipcompressedbitmap(_tempbc,__c.True,__c.True);
 break; }
case 3: {
 //BA.debugLineNum = 196;BA.debugLine="TempBC = GetGraphic2(Name, Index, 360 - Degree";
_tempbc = _getgraphic2(_name,_index,(int) (360-_degrees),__c.False,__c.False);
 //BA.debugLineNum = 197;BA.debugLine="TempBC = WorkingSpace.FlipCompressedBitmap(Tem";
_tempbc = _workingspace._flipcompressedbitmap(_tempbc,__c.Not(_data.VerticalSymmetry /*boolean*/ ),_data.VerticalSymmetry /*boolean*/ );
 break; }
}
;
 }else if(_degrees>=180) { 
 //BA.debugLineNum = 200;BA.debugLine="TempBC = GetGraphic2(Name, Index, Degrees - 180,";
_tempbc = _getgraphic2(_name,_index,(int) (_degrees-180),__c.False,__c.False);
 //BA.debugLineNum = 201;BA.debugLine="TempBC = WorkingSpace.FlipCompressedBitmap(TempB";
_tempbc = _workingspace._flipcompressedbitmap(_tempbc,__c.True,__c.True);
 }else {
 //BA.debugLineNum = 203;BA.debugLine="Dim OriginalBC As BitmapCreator = data.OriginalB";
_originalbc = (b4a.example.bitmapcreator)(_data.OriginalBCs /*anywheresoftware.b4a.objects.collections.List*/ .Get(_index));
 //BA.debugLineNum = 204;BA.debugLine="Dim r As B4XRect = FindRotatedRect(OriginalBC, D";
_r = _findrotatedrect(_originalbc,_degrees);
 //BA.debugLineNum = 205;BA.debugLine="Dim dt As DrawTask = WorkingSpace.CreateDrawTask";
_dt = _workingspace._createdrawtask((Object)(_originalbc),_originalbc._targetrect,(int) (_r.getWidth()/(double)2),(int) (_r.getHeight()/(double)2),__c.True);
 //BA.debugLineNum = 206;BA.debugLine="dt.Degrees = Degrees";
_dt.Degrees = _degrees;
 //BA.debugLineNum = 207;BA.debugLine="If r.Width > WorkingSpace.mWidth Or r.Height > W";
if (_r.getWidth()>_workingspace._mwidth || _r.getHeight()>_workingspace._mheight) { 
 //BA.debugLineNum = 208;BA.debugLine="Log(\"Increasing WorkingSpace size.\")";
__c.LogImpl("955836720","Increasing WorkingSpace size.",0);
 //BA.debugLineNum = 209;BA.debugLine="Dim WorkingSpace As BitmapCreator";
_workingspace = new b4a.example.bitmapcreator();
 //BA.debugLineNum = 210;BA.debugLine="WorkingSpace.Initialize(r.Width * 1.4, r.Height";
_workingspace._initialize(ba,(int) (_r.getWidth()*1.4),(int) (_r.getHeight()*1.4));
 //BA.debugLineNum = 211;BA.debugLine="InitializeIntsArray";
_initializeintsarray();
 }else {
 //BA.debugLineNum = 213;BA.debugLine="WorkingSpace.FillRect(xui.Color_Transparent, r)";
_workingspace._fillrect(_xui.Color_Transparent,_r);
 };
 //BA.debugLineNum = 215;BA.debugLine="If data.AntiAlias And Degrees Mod 90 <> 0 Then";
if (_data.AntiAlias /*boolean*/  && _degrees%90!=0) { 
 //BA.debugLineNum = 216;BA.debugLine="WorkingSpace.DrawRotatedCBC(m.Get(0), Degrees,";
_workingspace._drawrotatedcbc((b4a.example.bitmapcreator._compressedbc)(_m.Get((Object)(0))),(float) (_degrees),(int) (_r.getWidth()),(int) (_r.getHeight()),_aabuffer);
 }else {
 //BA.debugLineNum = 218;BA.debugLine="WorkingSpace.DrawBitmapCreatorTransformed(dt)";
_workingspace._drawbitmapcreatortransformed(_dt);
 };
 //BA.debugLineNum = 220;BA.debugLine="TempBC = WorkingSpace.ExtractCompressedBC(r, CBC";
_tempbc = _workingspace._extractcompressedbc(_r,_cbccache);
 };
 //BA.debugLineNum = 223;BA.debugLine="m.Put(key, TempBC)";
_m.Put((Object)(_key),(Object)(_tempbc));
 //BA.debugLineNum = 225;BA.debugLine="data.SizeOfAllCompressed = data.SizeOfAllCompress";
_data.SizeOfAllCompressed /*int*/  = (int) (_data.SizeOfAllCompressed /*int*/ +_tempbc.mBuffer.length);
 //BA.debugLineNum = 226;BA.debugLine="TotalSize = TotalSize + TempBC.mBuffer.Length";
_totalsize = (int) (_totalsize+_tempbc.mBuffer.length);
 //BA.debugLineNum = 227;BA.debugLine="If TotalSize > MAX_SIZE_OF_ALL_COMPRESSEDBCS Then";
if (_totalsize>_max_size_of_all_compressedbcs) { 
 //BA.debugLineNum = 228;BA.debugLine="TrimCache";
_trimcache();
 };
 //BA.debugLineNum = 231;BA.debugLine="Return TempBC";
if (true) return _tempbc;
 //BA.debugLineNum = 232;BA.debugLine="End Sub";
return null;
}
public int  _getgraphicscount(String _name) throws Exception{
b4a.example.x2spritegraphiccache._x2spritegraphicdata _data = null;
 //BA.debugLineNum = 62;BA.debugLine="Public Sub GetGraphicsCount(Name As String) As Int";
 //BA.debugLineNum = 63;BA.debugLine="Dim data As X2SpriteGraphicData = cache.Get(Name.";
_data = (b4a.example.x2spritegraphiccache._x2spritegraphicdata)(_cache.Get((Object)(_name.toLowerCase())));
 //BA.debugLineNum = 64;BA.debugLine="If data = Null Then Return 0";
if (_data== null) { 
if (true) return (int) (0);};
 //BA.debugLineNum = 65;BA.debugLine="Return data.OriginalBCs.Size";
if (true) return _data.OriginalBCs /*anywheresoftware.b4a.objects.collections.List*/ .getSize();
 //BA.debugLineNum = 66;BA.debugLine="End Sub";
return 0;
}
public anywheresoftware.b4a.objects.B2Vec2  _getgraphicsizemeters(String _name,int _index) throws Exception{
b4a.example.x2spritegraphiccache._x2spritegraphicdata _data = null;
b4a.example.bitmapcreator _bc = null;
anywheresoftware.b4a.objects.B2Vec2 _vec = null;
 //BA.debugLineNum = 53;BA.debugLine="Public Sub GetGraphicSizeMeters (Name As String, I";
 //BA.debugLineNum = 54;BA.debugLine="Dim data As X2SpriteGraphicData = cache.Get(Name.";
_data = (b4a.example.x2spritegraphiccache._x2spritegraphicdata)(_cache.Get((Object)(_name.toLowerCase())));
 //BA.debugLineNum = 55;BA.debugLine="Dim bc As BitmapCreator = data.OriginalBCs.Get(In";
_bc = (b4a.example.bitmapcreator)(_data.OriginalBCs /*anywheresoftware.b4a.objects.collections.List*/ .Get(_index));
 //BA.debugLineNum = 56;BA.debugLine="Dim vec As B2Vec2";
_vec = new anywheresoftware.b4a.objects.B2Vec2();
 //BA.debugLineNum = 57;BA.debugLine="vec.X = bc.mWidth / X2.mBCPixelsPerMeter";
_vec.setX((float) (_bc._mwidth/(double)_x2._mbcpixelspermeter /*float*/ ));
 //BA.debugLineNum = 58;BA.debugLine="vec.Y = bc.mHeight / X2.mBCPixelsPerMeter";
_vec.setY((float) (_bc._mheight/(double)_x2._mbcpixelspermeter /*float*/ ));
 //BA.debugLineNum = 59;BA.debugLine="Return vec";
if (true) return _vec;
 //BA.debugLineNum = 60;BA.debugLine="End Sub";
return null;
}
public String  _gettempname() throws Exception{
 //BA.debugLineNum = 47;BA.debugLine="Public Sub GetTempName As String";
 //BA.debugLineNum = 48;BA.debugLine="TempId = TempId + 1";
_tempid = (int) (_tempid+1);
 //BA.debugLineNum = 49;BA.debugLine="Return TempPrefix & TempId";
if (true) return _tempprefix+BA.NumberToString(_tempid);
 //BA.debugLineNum = 50;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba,b4a.example.x2utils _vx2) throws Exception{
innerInitialize(_ba);
byte[] _b = null;
 //BA.debugLineNum = 23;BA.debugLine="Public Sub Initialize (vX2 As X2Utils)";
 //BA.debugLineNum = 24;BA.debugLine="CBCCache.Initialize";
_cbccache.Initialize();
 //BA.debugLineNum = 25;BA.debugLine="CBCCache.ColorsMap.Initialize";
_cbccache.ColorsMap.Initialize();
 //BA.debugLineNum = 26;BA.debugLine="cache.Initialize";
_cache.Initialize();
 //BA.debugLineNum = 27;BA.debugLine="WorkingSpace.Initialize(300, 300)";
_workingspace._initialize(ba,(int) (300),(int) (300));
 //BA.debugLineNum = 28;BA.debugLine="Dim b(WorkingSpace.SAME_COLOR_LENGTH_FOR_CACHE *";
_b = new byte[(int) (_workingspace._same_color_length_for_cache*4*_workingspace._max_same_color_size+4)];
;
 //BA.debugLineNum = 29;BA.debugLine="CBCCache.mBuffer = b";
_cbccache.mBuffer = _b;
 //BA.debugLineNum = 30;BA.debugLine="X2 = vX2";
_x2 = _vx2;
 //BA.debugLineNum = 31;BA.debugLine="Transform.Initialize";
_transform.Initialize();
 //BA.debugLineNum = 32;BA.debugLine="RectShape.Initialize";
_rectshape.Initialize();
 //BA.debugLineNum = 33;BA.debugLine="OutputAABB.Initialize";
_outputaabb.Initialize();
 //BA.debugLineNum = 34;BA.debugLine="InitializeIntsArray";
_initializeintsarray();
 //BA.debugLineNum = 35;BA.debugLine="End Sub";
return "";
}
public String  _initializeintsarray() throws Exception{
int[] _intsarray = null;
 //BA.debugLineNum = 37;BA.debugLine="Private Sub InitializeIntsArray";
 //BA.debugLineNum = 38;BA.debugLine="AABuffer.Initialize";
_aabuffer.Initialize();
 //BA.debugLineNum = 42;BA.debugLine="Dim IntsArray(WorkingSpace.mWidth * WorkingSpace.";
_intsarray = new int[(int) (_workingspace._mwidth*_workingspace._mheight*5)];
;
 //BA.debugLineNum = 44;BA.debugLine="AABuffer.IntsArray = IntsArray";
_aabuffer.IntsArray = _intsarray;
 //BA.debugLineNum = 45;BA.debugLine="End Sub";
return "";
}
public b4a.example.x2spritegraphiccache._x2spritegraphicdata  _putgraphic(String _name,anywheresoftware.b4a.objects.collections.List _x2scaledbitmaps) throws Exception{
b4a.example.x2utils._x2scaledbitmap _sb = null;
boolean _antialias = false;
 //BA.debugLineNum = 86;BA.debugLine="Public Sub PutGraphic(Name As String, X2ScaledBitm";
 //BA.debugLineNum = 87;BA.debugLine="Dim sb As X2ScaledBitmap = X2ScaledBitmaps.Get(0)";
_sb = (b4a.example.x2utils._x2scaledbitmap)(_x2scaledbitmaps.Get((int) (0)));
 //BA.debugLineNum = 88;BA.debugLine="Dim antialias As Boolean = sb.Bmp.Width / sb.Scal";
_antialias = _sb.Bmp /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper*/ .getWidth()/(double)_sb.Scale /*float*/ *_sb.Bmp /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper*/ .getHeight()/(double)_sb.Scale /*float*/ <3000;
 //BA.debugLineNum = 89;BA.debugLine="If Name.StartsWith(TempPrefix) Then antialias = F";
if (_name.startsWith(_tempprefix)) { 
_antialias = __c.False;};
 //BA.debugLineNum = 90;BA.debugLine="Return PutGraphic2(Name, X2ScaledBitmaps, antiali";
if (true) return _putgraphic2(_name,_x2scaledbitmaps,_antialias,(int) (5));
 //BA.debugLineNum = 91;BA.debugLine="End Sub";
return null;
}
public b4a.example.x2spritegraphiccache._x2spritegraphicdata  _putgraphic2(String _name,anywheresoftware.b4a.objects.collections.List _x2scaledbitmaps,boolean _antialias,int _angleinterval) throws Exception{
b4a.example.x2spritegraphiccache._x2spritegraphicdata _data = null;
b4a.example.x2utils._x2scaledbitmap _sb = null;
b4a.example.bitmapcreator _bc = null;
anywheresoftware.b4a.objects.collections.Map _m = null;
b4a.example.bitmapcreator._compressedbc _cbc = null;
 //BA.debugLineNum = 97;BA.debugLine="Public Sub PutGraphic2(Name As String, X2ScaledBit";
 //BA.debugLineNum = 99;BA.debugLine="Log($\"New graphic: ${Name}\"$)";
__c.LogImpl("955640066",("New graphic: "+__c.SmartStringFormatter("",(Object)(_name))+""),0);
 //BA.debugLineNum = 101;BA.debugLine="Dim data As X2SpriteGraphicData";
_data = new b4a.example.x2spritegraphiccache._x2spritegraphicdata();
 //BA.debugLineNum = 102;BA.debugLine="data.Initialize";
_data.Initialize();
 //BA.debugLineNum = 103;BA.debugLine="data.Name = Name";
_data.Name /*String*/  = _name;
 //BA.debugLineNum = 104;BA.debugLine="data.MapsOfCompressedBCs.Initialize";
_data.MapsOfCompressedBCs /*anywheresoftware.b4a.objects.collections.List*/ .Initialize();
 //BA.debugLineNum = 105;BA.debugLine="data.OriginalBCs.Initialize";
_data.OriginalBCs /*anywheresoftware.b4a.objects.collections.List*/ .Initialize();
 //BA.debugLineNum = 106;BA.debugLine="data.LastUsed = DateTime.Now";
_data.LastUsed /*long*/  = __c.DateTime.getNow();
 //BA.debugLineNum = 107;BA.debugLine="For Each sb As X2ScaledBitmap In X2ScaledBitmaps";
{
final anywheresoftware.b4a.BA.IterableList group8 = _x2scaledbitmaps;
final int groupLen8 = group8.getSize()
;int index8 = 0;
;
for (; index8 < groupLen8;index8++){
_sb = (b4a.example.x2utils._x2scaledbitmap)(group8.Get(index8));
 //BA.debugLineNum = 108;BA.debugLine="Dim bc As BitmapCreator";
_bc = new b4a.example.bitmapcreator();
 //BA.debugLineNum = 109;BA.debugLine="bc.Initialize(sb.Bmp.Width / sb.Scale, sb.bmp.He";
_bc._initialize(ba,(int) (_sb.Bmp /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper*/ .getWidth()/(double)_sb.Scale /*float*/ ),(int) (_sb.Bmp /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper*/ .getHeight()/(double)_sb.Scale /*float*/ ));
 //BA.debugLineNum = 110;BA.debugLine="bc.CopyPixelsFromBitmap(sb.bmp)";
_bc._copypixelsfrombitmap(_sb.Bmp /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper*/ );
 //BA.debugLineNum = 111;BA.debugLine="data.OriginalBCs.Add(bc)";
_data.OriginalBCs /*anywheresoftware.b4a.objects.collections.List*/ .Add((Object)(_bc));
 //BA.debugLineNum = 112;BA.debugLine="Dim m As Map";
_m = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 113;BA.debugLine="m.Initialize";
_m.Initialize();
 //BA.debugLineNum = 114;BA.debugLine="Dim cbc As CompressedBC = bc.ExtractCompressedBC";
_cbc = _bc._extractcompressedbc(_bc._targetrect,_cbccache);
 //BA.debugLineNum = 115;BA.debugLine="m.Put(0, cbc)";
_m.Put((Object)(0),(Object)(_cbc));
 //BA.debugLineNum = 116;BA.debugLine="data.MapsOfCompressedBCs.Add(m)";
_data.MapsOfCompressedBCs /*anywheresoftware.b4a.objects.collections.List*/ .Add((Object)(_m.getObject()));
 //BA.debugLineNum = 117;BA.debugLine="data.SizeOfAllCompressed = data.SizeOfAllCompres";
_data.SizeOfAllCompressed /*int*/  = (int) (_data.SizeOfAllCompressed /*int*/ +_cbc.mBuffer.length);
 }
};
 //BA.debugLineNum = 119;BA.debugLine="data.AngleInterval = AngleInterval";
_data.AngleInterval /*int*/  = _angleinterval;
 //BA.debugLineNum = 120;BA.debugLine="data.AntiAlias = AntiAlias";
_data.AntiAlias /*boolean*/  = _antialias;
 //BA.debugLineNum = 121;BA.debugLine="cache.Put(data.Name.ToLowerCase, data)";
_cache.Put((Object)(_data.Name /*String*/ .toLowerCase()),(Object)(_data));
 //BA.debugLineNum = 122;BA.debugLine="TotalSize = TotalSize + data.SizeOfAllCompressed";
_totalsize = (int) (_totalsize+_data.SizeOfAllCompressed /*int*/ );
 //BA.debugLineNum = 123;BA.debugLine="Return data";
if (true) return _data;
 //BA.debugLineNum = 124;BA.debugLine="End Sub";
return null;
}
public b4a.example.x2spritegraphiccache._x2spritegraphicdata  _putgraphicbcs(String _name,anywheresoftware.b4a.objects.collections.List _bcs,boolean _antialias,int _angleinterval) throws Exception{
b4a.example.x2spritegraphiccache._x2spritegraphicdata _data = null;
b4a.example.bitmapcreator _bc = null;
anywheresoftware.b4a.objects.collections.Map _m = null;
b4a.example.bitmapcreator._compressedbc _cbc = null;
 //BA.debugLineNum = 128;BA.debugLine="Public Sub PutGraphicBCs(Name As String, BCs As Li";
 //BA.debugLineNum = 130;BA.debugLine="Log($\"New graphic: ${Name}\"$)";
__c.LogImpl("955705602",("New graphic: "+__c.SmartStringFormatter("",(Object)(_name))+""),0);
 //BA.debugLineNum = 132;BA.debugLine="Dim data As X2SpriteGraphicData";
_data = new b4a.example.x2spritegraphiccache._x2spritegraphicdata();
 //BA.debugLineNum = 133;BA.debugLine="data.Initialize";
_data.Initialize();
 //BA.debugLineNum = 134;BA.debugLine="data.Name = Name";
_data.Name /*String*/  = _name;
 //BA.debugLineNum = 135;BA.debugLine="data.MapsOfCompressedBCs.Initialize";
_data.MapsOfCompressedBCs /*anywheresoftware.b4a.objects.collections.List*/ .Initialize();
 //BA.debugLineNum = 136;BA.debugLine="data.OriginalBCs.Initialize";
_data.OriginalBCs /*anywheresoftware.b4a.objects.collections.List*/ .Initialize();
 //BA.debugLineNum = 137;BA.debugLine="data.LastUsed = DateTime.Now";
_data.LastUsed /*long*/  = __c.DateTime.getNow();
 //BA.debugLineNum = 138;BA.debugLine="data.OriginalBCs = BCs";
_data.OriginalBCs /*anywheresoftware.b4a.objects.collections.List*/  = _bcs;
 //BA.debugLineNum = 139;BA.debugLine="For Each bc As BitmapCreator In BCs";
{
final anywheresoftware.b4a.BA.IterableList group9 = _bcs;
final int groupLen9 = group9.getSize()
;int index9 = 0;
;
for (; index9 < groupLen9;index9++){
_bc = (b4a.example.bitmapcreator)(group9.Get(index9));
 //BA.debugLineNum = 140;BA.debugLine="Dim m As Map";
_m = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 141;BA.debugLine="m.Initialize";
_m.Initialize();
 //BA.debugLineNum = 142;BA.debugLine="Dim cbc As CompressedBC = bc.ExtractCompressedBC";
_cbc = _bc._extractcompressedbc(_bc._targetrect,_cbccache);
 //BA.debugLineNum = 143;BA.debugLine="m.Put(0, cbc)";
_m.Put((Object)(0),(Object)(_cbc));
 //BA.debugLineNum = 144;BA.debugLine="data.MapsOfCompressedBCs.Add(m)";
_data.MapsOfCompressedBCs /*anywheresoftware.b4a.objects.collections.List*/ .Add((Object)(_m.getObject()));
 //BA.debugLineNum = 145;BA.debugLine="data.SizeOfAllCompressed = data.SizeOfAllCompres";
_data.SizeOfAllCompressed /*int*/  = (int) (_data.SizeOfAllCompressed /*int*/ +_cbc.mBuffer.length);
 }
};
 //BA.debugLineNum = 147;BA.debugLine="data.AngleInterval = AngleInterval";
_data.AngleInterval /*int*/  = _angleinterval;
 //BA.debugLineNum = 148;BA.debugLine="data.AntiAlias = AntiAlias";
_data.AntiAlias /*boolean*/  = _antialias;
 //BA.debugLineNum = 149;BA.debugLine="cache.Put(data.Name.ToLowerCase, data)";
_cache.Put((Object)(_data.Name /*String*/ .toLowerCase()),(Object)(_data));
 //BA.debugLineNum = 150;BA.debugLine="TotalSize = TotalSize + data.SizeOfAllCompressed";
_totalsize = (int) (_totalsize+_data.SizeOfAllCompressed /*int*/ );
 //BA.debugLineNum = 151;BA.debugLine="Return data";
if (true) return _data;
 //BA.debugLineNum = 152;BA.debugLine="End Sub";
return null;
}
public String  _removegraphics(String _name) throws Exception{
b4a.example.x2spritegraphiccache._x2spritegraphicdata _data = null;
 //BA.debugLineNum = 257;BA.debugLine="Public Sub RemoveGraphics (Name As String)";
 //BA.debugLineNum = 259;BA.debugLine="Log(\"Remove graphic: \" & Name)";
__c.LogImpl("955967746","Remove graphic: "+_name,0);
 //BA.debugLineNum = 261;BA.debugLine="Dim data As X2SpriteGraphicData = cache.Get(Name.";
_data = (b4a.example.x2spritegraphiccache._x2spritegraphicdata)(_cache.Get((Object)(_name.toLowerCase())));
 //BA.debugLineNum = 262;BA.debugLine="TotalSize = TotalSize - data.SizeOfAllCompressed";
_totalsize = (int) (_totalsize-_data.SizeOfAllCompressed /*int*/ );
 //BA.debugLineNum = 263;BA.debugLine="cache.Remove(Name.ToLowerCase)";
_cache.Remove((Object)(_name.toLowerCase()));
 //BA.debugLineNum = 264;BA.debugLine="End Sub";
return "";
}
public String  _trimcache() throws Exception{
anywheresoftware.b4a.objects.collections.List _dates = null;
b4a.example.x2spritegraphiccache._x2spritegraphicdata _data = null;
int _i = 0;
anywheresoftware.b4a.objects.collections.Map _m = null;
b4a.example.bitmapcreator._compressedbc _zero = null;
 //BA.debugLineNum = 234;BA.debugLine="Private Sub TrimCache";
 //BA.debugLineNum = 235;BA.debugLine="Log(\"Trim Cache\")";
__c.LogImpl("955902209","Trim Cache",0);
 //BA.debugLineNum = 236;BA.debugLine="Log($\"Before: ${TotalSize}\"$)";
__c.LogImpl("955902210",("Before: "+__c.SmartStringFormatter("",(Object)(_totalsize))+""),0);
 //BA.debugLineNum = 237;BA.debugLine="Dim dates As List";
_dates = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 238;BA.debugLine="dates.Initialize";
_dates.Initialize();
 //BA.debugLineNum = 239;BA.debugLine="For Each data As X2SpriteGraphicData In cache.Val";
{
final anywheresoftware.b4a.BA.IterableList group5 = _cache.Values();
final int groupLen5 = group5.getSize()
;int index5 = 0;
;
for (; index5 < groupLen5;index5++){
_data = (b4a.example.x2spritegraphiccache._x2spritegraphicdata)(group5.Get(index5));
 //BA.debugLineNum = 240;BA.debugLine="If data.SizeOfAllCompressed > 0 Then dates.Add(d";
if (_data.SizeOfAllCompressed /*int*/ >0) { 
_dates.Add((Object)(_data));};
 }
};
 //BA.debugLineNum = 242;BA.debugLine="dates.SortType(\"LastUsed\", True)";
_dates.SortType("LastUsed",__c.True);
 //BA.debugLineNum = 243;BA.debugLine="For i = 0 To dates.Size / 2";
{
final int step9 = 1;
final int limit9 = (int) (_dates.getSize()/(double)2);
_i = (int) (0) ;
for (;_i <= limit9 ;_i = _i + step9 ) {
 //BA.debugLineNum = 244;BA.debugLine="Dim data As X2SpriteGraphicData = dates.Get(i)";
_data = (b4a.example.x2spritegraphiccache._x2spritegraphicdata)(_dates.Get(_i));
 //BA.debugLineNum = 245;BA.debugLine="For Each m As Map In data.MapsOfCompressedBCs";
_m = new anywheresoftware.b4a.objects.collections.Map();
{
final anywheresoftware.b4a.BA.IterableList group11 = _data.MapsOfCompressedBCs /*anywheresoftware.b4a.objects.collections.List*/ ;
final int groupLen11 = group11.getSize()
;int index11 = 0;
;
for (; index11 < groupLen11;index11++){
_m = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(group11.Get(index11)));
 //BA.debugLineNum = 246;BA.debugLine="Dim zero As CompressedBC = m.Get(0)";
_zero = (b4a.example.bitmapcreator._compressedbc)(_m.Get((Object)(0)));
 //BA.debugLineNum = 247;BA.debugLine="m.Clear";
_m.Clear();
 //BA.debugLineNum = 248;BA.debugLine="m.Put(0, zero)";
_m.Put((Object)(0),(Object)(_zero));
 }
};
 //BA.debugLineNum = 250;BA.debugLine="TotalSize = TotalSize - data.SizeOfAllCompressed";
_totalsize = (int) (_totalsize-_data.SizeOfAllCompressed /*int*/ );
 //BA.debugLineNum = 251;BA.debugLine="data.SizeOfAllCompressed = 0";
_data.SizeOfAllCompressed /*int*/  = (int) (0);
 }
};
 //BA.debugLineNum = 253;BA.debugLine="Log($\"After: ${TotalSize}\"$)";
__c.LogImpl("955902227",("After: "+__c.SmartStringFormatter("",(Object)(_totalsize))+""),0);
 //BA.debugLineNum = 254;BA.debugLine="End Sub";
return "";
}
public String  _warmgraphic(String _name) throws Exception{
long _n = 0L;
b4a.example.x2spritegraphiccache._x2spritegraphicdata _data = null;
int _i = 0;
int _degrees = 0;
 //BA.debugLineNum = 70;BA.debugLine="Public Sub WarmGraphic (Name As String)";
 //BA.debugLineNum = 71;BA.debugLine="Dim n As Long = DateTime.Now";
_n = __c.DateTime.getNow();
 //BA.debugLineNum = 72;BA.debugLine="Name = Name.ToLowerCase";
_name = _name.toLowerCase();
 //BA.debugLineNum = 73;BA.debugLine="Dim data As X2SpriteGraphicData = cache.Get(Name)";
_data = (b4a.example.x2spritegraphiccache._x2spritegraphicdata)(_cache.Get((Object)(_name)));
 //BA.debugLineNum = 74;BA.debugLine="For i = 0 To data.MapsOfCompressedBCs.Size - 1";
{
final int step4 = 1;
final int limit4 = (int) (_data.MapsOfCompressedBCs /*anywheresoftware.b4a.objects.collections.List*/ .getSize()-1);
_i = (int) (0) ;
for (;_i <= limit4 ;_i = _i + step4 ) {
 //BA.debugLineNum = 75;BA.debugLine="For degrees = 0 To 359 Step data.AngleInterval";
{
final int step5 = _data.AngleInterval /*int*/ ;
final int limit5 = (int) (359);
_degrees = (int) (0) ;
for (;(step5 > 0 && _degrees <= limit5) || (step5 < 0 && _degrees >= limit5) ;_degrees = ((int)(0 + _degrees + step5))  ) {
 //BA.debugLineNum = 76;BA.debugLine="X2.GraphicCache.GetGraphic2(Name, i, degrees, F";
_x2._graphiccache /*b4a.example.x2spritegraphiccache*/ ._getgraphic2 /*b4a.example.bitmapcreator._compressedbc*/ (_name,_i,_degrees,__c.False,__c.False);
 }
};
 }
};
 //BA.debugLineNum = 80;BA.debugLine="Log($\"Warm graphic: ${Name}, ${DateTime.Now - n}";
__c.LogImpl("955509002",("Warm graphic: "+__c.SmartStringFormatter("",(Object)(_name))+", "+__c.SmartStringFormatter("",(Object)(__c.DateTime.getNow()-_n))+" ms"),0);
 //BA.debugLineNum = 82;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
