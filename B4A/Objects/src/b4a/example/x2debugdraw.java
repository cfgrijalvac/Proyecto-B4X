package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class x2debugdraw extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.example.x2debugdraw");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.example.x2debugdraw.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public anywheresoftware.b4a.objects.B4XCanvas _cvs = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _panel = null;
public b4a.example.x2utils _x2 = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _imageview = null;
public float _debugscale = 0f;
public anywheresoftware.b4a.objects.collections.List _markedpoints = null;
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
 //BA.debugLineNum = 3;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 4;BA.debugLine="Private xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 5;BA.debugLine="Public cvs As B4XCanvas";
_cvs = new anywheresoftware.b4a.objects.B4XCanvas();
 //BA.debugLineNum = 6;BA.debugLine="Private panel As B4XView";
_panel = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 7;BA.debugLine="Private X2 As X2Utils";
_x2 = new b4a.example.x2utils();
 //BA.debugLineNum = 8;BA.debugLine="Private ImageView As B4XView";
_imageview = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 9;BA.debugLine="Private DebugScale As Float = 1/2";
_debugscale = (float) (1/(double)2);
 //BA.debugLineNum = 10;BA.debugLine="Public MarkedPoints As List";
_markedpoints = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 11;BA.debugLine="End Sub";
return "";
}
public String  _draw(b4a.example.x2utils._x2gamestep _gs,anywheresoftware.b4a.objects.collections.Map _visiblebodies) throws Exception{
anywheresoftware.b4a.objects.B2Body _body = null;
anywheresoftware.b4a.objects.B2Fixture _fixture = null;
 //BA.debugLineNum = 27;BA.debugLine="Public Sub Draw (gs As X2GameStep, VisibleBodies A";
 //BA.debugLineNum = 28;BA.debugLine="cvs.ClearRect(cvs.TargetRect)";
_cvs.ClearRect(_cvs.getTargetRect());
 //BA.debugLineNum = 29;BA.debugLine="DrawGrid";
_drawgrid();
 //BA.debugLineNum = 30;BA.debugLine="For Each body As B2Body In VisibleBodies.Keys";
{
final anywheresoftware.b4a.BA.IterableList group3 = _visiblebodies.Keys();
final int groupLen3 = group3.getSize()
;int index3 = 0;
;
for (; index3 < groupLen3;index3++){
_body = (anywheresoftware.b4a.objects.B2Body)(group3.Get(index3));
 //BA.debugLineNum = 31;BA.debugLine="If body.IsInitialized = False Then Continue";
if (_body.getIsInitialized()==__c.False) { 
if (true) continue;};
 //BA.debugLineNum = 32;BA.debugLine="Dim fixture As B2Fixture = body.FirstFixture";
_fixture = _body.getFirstFixture();
 //BA.debugLineNum = 33;BA.debugLine="Do While fixture <> Null";
while (_fixture!= null) {
 //BA.debugLineNum = 34;BA.debugLine="DrawShape (body, fixture.Shape, body.Tag)";
_drawshape(_body,_fixture.getShape(),(b4a.example.x2bodywrapper)(_body.getTag()));
 //BA.debugLineNum = 35;BA.debugLine="fixture = fixture.NextFixture";
_fixture = _fixture.NextFixture();
 }
;
 }
};
 //BA.debugLineNum = 38;BA.debugLine="DrawContactPoints";
_drawcontactpoints();
 //BA.debugLineNum = 39;BA.debugLine="DrawJoints";
_drawjoints();
 //BA.debugLineNum = 40;BA.debugLine="DrawMarkedPoints";
_drawmarkedpoints();
 //BA.debugLineNum = 41;BA.debugLine="X2.SetBitmapWithFitOrFill(ImageView, cvs.CreateBi";
_x2._setbitmapwithfitorfill /*String*/ (_imageview,_cvs.CreateBitmap());
 //BA.debugLineNum = 42;BA.debugLine="End Sub";
return "";
}
public String  _drawcontactpoints() throws Exception{
anywheresoftware.b4a.objects.B2Contact _contact = null;
anywheresoftware.b4a.objects.B2WorldManifold _wm = null;
int _i = 0;
anywheresoftware.b4a.objects.B2Vec2 _worldpoint = null;
anywheresoftware.b4a.objects.B2Vec2 _vec = null;
 //BA.debugLineNum = 80;BA.debugLine="Private Sub DrawContactPoints";
 //BA.debugLineNum = 81;BA.debugLine="Dim contact As B2Contact = X2.mWorld.FirstContact";
_contact = _x2._mworld /*anywheresoftware.b4a.objects.B2World*/ .FirstContact();
 //BA.debugLineNum = 82;BA.debugLine="Dim wm As B2WorldManifold";
_wm = new anywheresoftware.b4a.objects.B2WorldManifold();
 //BA.debugLineNum = 83;BA.debugLine="Do While contact <> Null";
while (_contact!= null) {
 //BA.debugLineNum = 84;BA.debugLine="contact.GetWorldManifold(wm)";
_contact.GetWorldManifold(_wm);
 //BA.debugLineNum = 85;BA.debugLine="For i = 0 To wm.PointCount - 1";
{
final int step5 = 1;
final int limit5 = (int) (_wm.PointCount-1);
_i = (int) (0) ;
for (;_i <= limit5 ;_i = _i + step5 ) {
 //BA.debugLineNum = 86;BA.debugLine="Dim WorldPoint As B2Vec2 = wm.GetPoint(i)";
_worldpoint = _wm.GetPoint(_i);
 //BA.debugLineNum = 87;BA.debugLine="Dim vec As B2Vec2 = X2.WorldPointToMainBC(World";
_vec = _x2._worldpointtomainbc /*anywheresoftware.b4a.objects.B2Vec2*/ (_worldpoint.getX(),_worldpoint.getY());
 //BA.debugLineNum = 88;BA.debugLine="vec.MultiplyThis(DebugScale)";
_vec.MultiplyThis(_debugscale);
 //BA.debugLineNum = 89;BA.debugLine="cvs.DrawCircle(vec.X, vec.Y, 3, 0xFFFF2E00, Tru";
_cvs.DrawCircle(_vec.getX(),_vec.getY(),(float) (3),((int)0xffff2e00),__c.True,(float) (0));
 }
};
 //BA.debugLineNum = 91;BA.debugLine="contact = contact.NextContact";
_contact = _contact.NextContact();
 }
;
 //BA.debugLineNum = 93;BA.debugLine="End Sub";
return "";
}
public String  _drawgrid() throws Exception{
anywheresoftware.b4a.objects.B2Vec2 _vec1 = null;
anywheresoftware.b4a.objects.B2Vec2 _vec2 = null;
int _clr = 0;
int _y = 0;
int _x = 0;
 //BA.debugLineNum = 44;BA.debugLine="Private Sub DrawGrid";
 //BA.debugLineNum = 45;BA.debugLine="Dim vec1, vec2 As B2Vec2";
_vec1 = new anywheresoftware.b4a.objects.B2Vec2();
_vec2 = new anywheresoftware.b4a.objects.B2Vec2();
 //BA.debugLineNum = 46;BA.debugLine="Dim clr As Int";
_clr = 0;
 //BA.debugLineNum = 47;BA.debugLine="For y = Ceil(X2.ScreenAABB.BottomLeft.Y) To Floor";
{
final int step3 = 1;
final int limit3 = (int) (__c.Floor(_x2._screenaabb /*anywheresoftware.b4a.objects.B2AABB*/ .getTopRight().getY()));
_y = (int) (__c.Ceil(_x2._screenaabb /*anywheresoftware.b4a.objects.B2AABB*/ .getBottomLeft().getY())) ;
for (;_y <= limit3 ;_y = _y + step3 ) {
 //BA.debugLineNum = 48;BA.debugLine="For x = Ceil(X2.ScreenAABB.BottomLeft.x) To Floo";
{
final int step4 = 1;
final int limit4 = (int) (__c.Floor(_x2._screenaabb /*anywheresoftware.b4a.objects.B2AABB*/ .getTopRight().getX()));
_x = (int) (__c.Ceil(_x2._screenaabb /*anywheresoftware.b4a.objects.B2AABB*/ .getBottomLeft().getX())) ;
for (;_x <= limit4 ;_x = _x + step4 ) {
 //BA.debugLineNum = 49;BA.debugLine="vec1.X = x - 0.05";
_vec1.setX((float) (_x-0.05));
 //BA.debugLineNum = 50;BA.debugLine="vec2.X = x + 0.05";
_vec2.setX((float) (_x+0.05));
 //BA.debugLineNum = 51;BA.debugLine="vec1.Y = y";
_vec1.setY((float) (_y));
 //BA.debugLineNum = 52;BA.debugLine="vec2.Y = y";
_vec2.setY((float) (_y));
 //BA.debugLineNum = 53;BA.debugLine="If y = 0 Then clr = xui.Color_Blue Else clr = x";
if (_y==0) { 
_clr = _xui.Color_Blue;}
else {
_clr = _xui.Color_White;};
 //BA.debugLineNum = 54;BA.debugLine="DrawTwoVertices(vec1, vec2, clr)";
_drawtwovertices(_vec1,_vec2,_clr);
 //BA.debugLineNum = 55;BA.debugLine="vec1.X = x";
_vec1.setX((float) (_x));
 //BA.debugLineNum = 56;BA.debugLine="vec2.X = x";
_vec2.setX((float) (_x));
 //BA.debugLineNum = 57;BA.debugLine="vec1.Y = y - 0.05";
_vec1.setY((float) (_y-0.05));
 //BA.debugLineNum = 58;BA.debugLine="vec2.Y = y + 0.05";
_vec2.setY((float) (_y+0.05));
 //BA.debugLineNum = 59;BA.debugLine="If x = 0 Then clr = xui.Color_Blue Else clr = x";
if (_x==0) { 
_clr = _xui.Color_Blue;}
else {
_clr = _xui.Color_White;};
 //BA.debugLineNum = 60;BA.debugLine="DrawTwoVertices(vec1, vec2, clr)";
_drawtwovertices(_vec1,_vec2,_clr);
 }
};
 }
};
 //BA.debugLineNum = 63;BA.debugLine="End Sub";
return "";
}
public String  _drawjoints() throws Exception{
int _jointscolor = 0;
anywheresoftware.b4a.objects.joints.B2Joint _joint = null;
 //BA.debugLineNum = 69;BA.debugLine="Private Sub DrawJoints";
 //BA.debugLineNum = 70;BA.debugLine="Dim JointsColor As Int = 0xFF00F2FF";
_jointscolor = ((int)0xff00f2ff);
 //BA.debugLineNum = 71;BA.debugLine="Dim Joint As B2Joint = X2.mWorld.FirstJoint";
_joint = _x2._mworld /*anywheresoftware.b4a.objects.B2World*/ .FirstJoint();
 //BA.debugLineNum = 72;BA.debugLine="Do While Joint <> Null";
while (_joint!= null) {
 //BA.debugLineNum = 73;BA.debugLine="DrawTwoVertices(Joint.BodyA.Position, Joint.Anch";
_drawtwovertices(_joint.getBodyA().getPosition(),_joint.getAnchorA(),_jointscolor);
 //BA.debugLineNum = 74;BA.debugLine="DrawTwoVertices(Joint.AnchorA, Joint.AnchorB, Jo";
_drawtwovertices(_joint.getAnchorA(),_joint.getAnchorB(),_jointscolor);
 //BA.debugLineNum = 75;BA.debugLine="DrawTwoVertices(Joint.AnchorB, Joint.BodyB.Posit";
_drawtwovertices(_joint.getAnchorB(),_joint.getBodyB().getPosition(),_jointscolor);
 //BA.debugLineNum = 76;BA.debugLine="Joint = Joint.NextJoint";
_joint = _joint.NextJoint();
 }
;
 //BA.debugLineNum = 78;BA.debugLine="End Sub";
return "";
}
public String  _drawmarkedpoints() throws Exception{
anywheresoftware.b4a.objects.B2Vec2 _vec = null;
anywheresoftware.b4a.objects.B2Vec2 _v = null;
 //BA.debugLineNum = 95;BA.debugLine="Private Sub DrawMarkedPoints";
 //BA.debugLineNum = 96;BA.debugLine="For Each vec As B2Vec2 In MarkedPoints";
{
final anywheresoftware.b4a.BA.IterableList group1 = _markedpoints;
final int groupLen1 = group1.getSize()
;int index1 = 0;
;
for (; index1 < groupLen1;index1++){
_vec = (anywheresoftware.b4a.objects.B2Vec2)(group1.Get(index1));
 //BA.debugLineNum = 97;BA.debugLine="Dim v As B2Vec2 = X2.WorldPointToMainBC(vec.X, v";
_v = _x2._worldpointtomainbc /*anywheresoftware.b4a.objects.B2Vec2*/ (_vec.getX(),_vec.getY());
 //BA.debugLineNum = 98;BA.debugLine="v.MultiplyThis(DebugScale)";
_v.MultiplyThis(_debugscale);
 //BA.debugLineNum = 99;BA.debugLine="cvs.DrawCircle(v.X, v.Y, 3, 0xFF78FF71, True, 0)";
_cvs.DrawCircle(_v.getX(),_v.getY(),(float) (3),((int)0xff78ff71),__c.True,(float) (0));
 }
};
 //BA.debugLineNum = 101;BA.debugLine="MarkedPoints.Clear";
_markedpoints.Clear();
 //BA.debugLineNum = 102;BA.debugLine="End Sub";
return "";
}
public String  _drawshape(anywheresoftware.b4a.objects.B2Body _body,anywheresoftware.b4a.objects.B2Shape.ConcreteB2Shape _shape,b4a.example.x2bodywrapper _bw) throws Exception{
int _clr = 0;
anywheresoftware.b4a.objects.B2Vec2 _vec = null;
anywheresoftware.b4a.objects.B2Shape.B2CircleShape _circle = null;
anywheresoftware.b4a.objects.B2Shape.B2EdgeShape _edge = null;
anywheresoftware.b4a.objects.B2Shape.B2PolygonShape _polygon = null;
anywheresoftware.b4a.objects.B2Vec2 _prevvertex = null;
int _i = 0;
anywheresoftware.b4a.objects.B2Vec2 _vertex = null;
anywheresoftware.b4a.objects.B2Shape.B2ChainShape _chain = null;
 //BA.debugLineNum = 104;BA.debugLine="Private Sub DrawShape (body As B2Body, shape As B2";
 //BA.debugLineNum = 105;BA.debugLine="Dim clr As Int = 0xFF0200FF";
_clr = ((int)0xff0200ff);
 //BA.debugLineNum = 106;BA.debugLine="If body.IsColliding Then";
if (_body.getIsColliding()) { 
 //BA.debugLineNum = 107;BA.debugLine="clr = 0xFFFFC700";
_clr = ((int)0xffffc700);
 //BA.debugLineNum = 108;BA.debugLine="If body.GetContactList(True).Size > 0 Then";
if (_body.GetContactList(__c.True).getSize()>0) { 
 //BA.debugLineNum = 109;BA.debugLine="clr = 0xFFFF2E00";
_clr = ((int)0xffff2e00);
 };
 };
 //BA.debugLineNum = 112;BA.debugLine="If body.Awake = False Then";
if (_body.getAwake()==__c.False) { 
 //BA.debugLineNum = 113;BA.debugLine="clr = xui.Color_Green";
_clr = _xui.Color_Green;
 };
 //BA.debugLineNum = 116;BA.debugLine="Dim vec As B2Vec2 = body.WorldCenter";
_vec = _body.getWorldCenter();
 //BA.debugLineNum = 117;BA.debugLine="vec = X2.WorldPointToMainBC(vec.X, vec.Y)";
_vec = _x2._worldpointtomainbc /*anywheresoftware.b4a.objects.B2Vec2*/ (_vec.getX(),_vec.getY());
 //BA.debugLineNum = 118;BA.debugLine="vec.MultiplyThis(DebugScale)";
_vec.MultiplyThis(_debugscale);
 //BA.debugLineNum = 119;BA.debugLine="cvs.DrawCircle(vec.X, vec.Y, 1, clr, True, 0)";
_cvs.DrawCircle(_vec.getX(),_vec.getY(),(float) (1),_clr,__c.True,(float) (0));
 //BA.debugLineNum = 120;BA.debugLine="vec = body.Position";
_vec = _body.getPosition();
 //BA.debugLineNum = 121;BA.debugLine="vec = X2.WorldPointToMainBC(vec.X, vec.Y)";
_vec = _x2._worldpointtomainbc /*anywheresoftware.b4a.objects.B2Vec2*/ (_vec.getX(),_vec.getY());
 //BA.debugLineNum = 122;BA.debugLine="vec.MultiplyThis(DebugScale)";
_vec.MultiplyThis(_debugscale);
 //BA.debugLineNum = 123;BA.debugLine="cvs.DrawCircle(vec.X, vec.Y, 2, 0xFFFF0096, False";
_cvs.DrawCircle(_vec.getX(),_vec.getY(),(float) (2),((int)0xffff0096),__c.False,(float) (2));
 //BA.debugLineNum = 124;BA.debugLine="If bw.DebugDrawColor <> 0 Then clr = bw.DebugDraw";
if (_bw._debugdrawcolor /*int*/ !=0) { 
_clr = _bw._debugdrawcolor /*int*/ ;};
 //BA.debugLineNum = 125;BA.debugLine="Select shape.ShapeType";
switch (BA.switchObjectToInt(_shape.getShapeType(),_shape.SHAPE_CIRCLE,_shape.SHAPE_EDGE,_shape.SHAPE_POLYGON,_shape.SHAPE_CHAIN)) {
case 0: {
 //BA.debugLineNum = 127;BA.debugLine="Dim circle As B2CircleShape = shape";
_circle = new anywheresoftware.b4a.objects.B2Shape.B2CircleShape();
_circle = (anywheresoftware.b4a.objects.B2Shape.B2CircleShape) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B2Shape.B2CircleShape(), (org.jbox2d.collision.shapes.CircleShape)(_shape.getObject()));
 //BA.debugLineNum = 128;BA.debugLine="Dim vec As B2Vec2 = body.GetWorldPoint(circle.S";
_vec = _body.GetWorldPoint(_circle.getSupportVertex());
 //BA.debugLineNum = 129;BA.debugLine="vec = X2.WorldPointToMainBC(vec.X, vec.Y)";
_vec = _x2._worldpointtomainbc /*anywheresoftware.b4a.objects.B2Vec2*/ (_vec.getX(),_vec.getY());
 //BA.debugLineNum = 130;BA.debugLine="vec.MultiplyThis(DebugScale)";
_vec.MultiplyThis(_debugscale);
 //BA.debugLineNum = 131;BA.debugLine="cvs.DrawCircle(vec.X, vec.Y, X2.MetersToBCPixel";
_cvs.DrawCircle(_vec.getX(),_vec.getY(),(float) (_x2._meterstobcpixels /*int*/ (_circle.getRadius())*_debugscale),_clr,__c.False,(float) (1));
 break; }
case 1: {
 //BA.debugLineNum = 133;BA.debugLine="Dim edge As B2EdgeShape = shape";
_edge = new anywheresoftware.b4a.objects.B2Shape.B2EdgeShape();
_edge = (anywheresoftware.b4a.objects.B2Shape.B2EdgeShape) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B2Shape.B2EdgeShape(), (org.jbox2d.collision.shapes.EdgeShape)(_shape.getObject()));
 //BA.debugLineNum = 134;BA.debugLine="DrawTwoVertices(body.GetWorldPoint(edge.Vertex1";
_drawtwovertices(_body.GetWorldPoint(_edge.getVertex1()),_body.GetWorldPoint(_edge.getVertex2()),_clr);
 break; }
case 2: {
 //BA.debugLineNum = 136;BA.debugLine="Dim polygon As B2PolygonShape = shape";
_polygon = new anywheresoftware.b4a.objects.B2Shape.B2PolygonShape();
_polygon = (anywheresoftware.b4a.objects.B2Shape.B2PolygonShape) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B2Shape.B2PolygonShape(), (org.jbox2d.collision.shapes.PolygonShape)(_shape.getObject()));
 //BA.debugLineNum = 137;BA.debugLine="Dim PrevVertex As B2Vec2 = body.GetWorldPoint(p";
_prevvertex = _body.GetWorldPoint(_polygon.GetVertex((int) (0)));
 //BA.debugLineNum = 138;BA.debugLine="For i = 1 To polygon.VertexCount - 1";
{
final int step33 = 1;
final int limit33 = (int) (_polygon.getVertexCount()-1);
_i = (int) (1) ;
for (;_i <= limit33 ;_i = _i + step33 ) {
 //BA.debugLineNum = 139;BA.debugLine="Dim vertex As B2Vec2 = body.GetWorldPoint(poly";
_vertex = _body.GetWorldPoint(_polygon.GetVertex(_i));
 //BA.debugLineNum = 140;BA.debugLine="DrawTwoVertices(PrevVertex, vertex, clr)";
_drawtwovertices(_prevvertex,_vertex,_clr);
 //BA.debugLineNum = 141;BA.debugLine="PrevVertex = vertex";
_prevvertex = _vertex;
 }
};
 //BA.debugLineNum = 143;BA.debugLine="DrawTwoVertices(PrevVertex, body.GetWorldPoint(";
_drawtwovertices(_prevvertex,_body.GetWorldPoint(_polygon.GetVertex((int) (0))),_clr);
 break; }
case 3: {
 //BA.debugLineNum = 145;BA.debugLine="Dim chain As B2ChainShape = shape";
_chain = new anywheresoftware.b4a.objects.B2Shape.B2ChainShape();
_chain = (anywheresoftware.b4a.objects.B2Shape.B2ChainShape) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B2Shape.B2ChainShape(), (org.jbox2d.collision.shapes.ChainShape)(_shape.getObject()));
 //BA.debugLineNum = 146;BA.debugLine="Dim edge As B2EdgeShape";
_edge = new anywheresoftware.b4a.objects.B2Shape.B2EdgeShape();
 //BA.debugLineNum = 147;BA.debugLine="edge.Initialize(Null, Null)";
_edge.Initialize((anywheresoftware.b4a.objects.B2Vec2)(__c.Null),(anywheresoftware.b4a.objects.B2Vec2)(__c.Null));
 //BA.debugLineNum = 148;BA.debugLine="For i = 0 To chain.EdgeCount - 1";
{
final int step43 = 1;
final int limit43 = (int) (_chain.getEdgeCount()-1);
_i = (int) (0) ;
for (;_i <= limit43 ;_i = _i + step43 ) {
 //BA.debugLineNum = 149;BA.debugLine="chain.GetEdge(i, edge)";
_chain.GetEdge(_i,_edge);
 //BA.debugLineNum = 150;BA.debugLine="DrawTwoVertices(body.GetWorldPoint(edge.Vertex";
_drawtwovertices(_body.GetWorldPoint(_edge.getVertex1()),_body.GetWorldPoint(_edge.getVertex2()),_clr);
 }
};
 break; }
}
;
 //BA.debugLineNum = 153;BA.debugLine="End Sub";
return "";
}
public String  _drawtwovertices(anywheresoftware.b4a.objects.B2Vec2 _vec1,anywheresoftware.b4a.objects.B2Vec2 _vec2,int _clr) throws Exception{
 //BA.debugLineNum = 155;BA.debugLine="Private Sub DrawTwoVertices(vec1 As B2Vec2, vec2 A";
 //BA.debugLineNum = 157;BA.debugLine="vec1 = X2.WorldPointToMainBC(vec1.X, vec1.Y)";
_vec1 = _x2._worldpointtomainbc /*anywheresoftware.b4a.objects.B2Vec2*/ (_vec1.getX(),_vec1.getY());
 //BA.debugLineNum = 158;BA.debugLine="vec1.MultiplyThis(DebugScale)";
_vec1.MultiplyThis(_debugscale);
 //BA.debugLineNum = 159;BA.debugLine="vec2 = X2.WorldPointToMainBC(vec2.X, vec2.Y)";
_vec2 = _x2._worldpointtomainbc /*anywheresoftware.b4a.objects.B2Vec2*/ (_vec2.getX(),_vec2.getY());
 //BA.debugLineNum = 160;BA.debugLine="vec2.MultiplyThis(DebugScale)";
_vec2.MultiplyThis(_debugscale);
 //BA.debugLineNum = 161;BA.debugLine="cvs.DrawLine(vec1.X, vec1.Y, vec2.X, vec2.Y, clr,";
_cvs.DrawLine(_vec1.getX(),_vec1.getY(),_vec2.getX(),_vec2.getY(),_clr,(float) (1));
 //BA.debugLineNum = 162;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.B4XViewWrapper _parent,b4a.example.x2utils _vx2) throws Exception{
innerInitialize(_ba);
anywheresoftware.b4a.objects.ImageViewWrapper _iv = null;
 //BA.debugLineNum = 13;BA.debugLine="Public Sub Initialize (Parent As B4XView, vX2 As X";
 //BA.debugLineNum = 14;BA.debugLine="panel = xui.CreatePanel(\"\")";
_panel = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 15;BA.debugLine="X2 = vX2";
_x2 = _vx2;
 //BA.debugLineNum = 16;BA.debugLine="panel.SetLayoutAnimated(0, 0, 0, X2.MainBC.mWidth";
_panel.SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) (_x2._mainbc /*b4a.example.bitmapcreator*/ ._mwidth*_debugscale),(int) (_x2._mainbc /*b4a.example.bitmapcreator*/ ._mheight*_debugscale));
 //BA.debugLineNum = 17;BA.debugLine="Dim iv As ImageView";
_iv = new anywheresoftware.b4a.objects.ImageViewWrapper();
 //BA.debugLineNum = 18;BA.debugLine="iv.Initialize(\"\")";
_iv.Initialize(ba,"");
 //BA.debugLineNum = 19;BA.debugLine="ImageView = iv";
_imageview = (anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_iv.getObject()));
 //BA.debugLineNum = 20;BA.debugLine="ImageView.Enabled = False";
_imageview.setEnabled(__c.False);
 //BA.debugLineNum = 21;BA.debugLine="Parent.AddView(ImageView, 1dip, 1dip, 1dip, 1dip)";
_parent.AddView((android.view.View)(_imageview.getObject()),__c.DipToCurrent((int) (1)),__c.DipToCurrent((int) (1)),__c.DipToCurrent((int) (1)),__c.DipToCurrent((int) (1)));
 //BA.debugLineNum = 22;BA.debugLine="cvs.Initialize(panel)";
_cvs.Initialize(_panel);
 //BA.debugLineNum = 23;BA.debugLine="MarkedPoints.Initialize";
_markedpoints.Initialize();
 //BA.debugLineNum = 24;BA.debugLine="Resize";
_resize();
 //BA.debugLineNum = 25;BA.debugLine="End Sub";
return "";
}
public String  _resize() throws Exception{
 //BA.debugLineNum = 65;BA.debugLine="Public Sub Resize";
 //BA.debugLineNum = 66;BA.debugLine="ImageView.SetLayoutAnimated(0, X2.mTargetView.Lef";
_imageview.SetLayoutAnimated((int) (0),_x2._mtargetview /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getLeft(),_x2._mtargetview /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getTop(),_x2._mtargetview /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getWidth(),_x2._mtargetview /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getHeight());
 //BA.debugLineNum = 67;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
