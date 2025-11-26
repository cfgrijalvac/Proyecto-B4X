package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class x2tilemap extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.example.x2tilemap");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.example.x2tilemap.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.collections.JSONParser _parser = null;
public anywheresoftware.b4a.objects.collections.Map _tilesets = null;
public float _tilewidthmeters = 0f;
public float _tileheightmeters = 0f;
public int _originaltilewidthpixels = 0;
public int _originaltileheightpixels = 0;
public int _tilewidthpixels = 0;
public int _tileheightpixels = 0;
public float _meterstopixelsx = 0f;
public float _meterstopixelsy = 0f;
public int _mapbottomyoriginalpixels = 0;
public int _tilesperrow = 0;
public int _tilespercolumn = 0;
public b4a.example.bitmapcreator _singletilebc = null;
public anywheresoftware.b4a.objects.collections.Map _layers = null;
public anywheresoftware.b4a.objects.collections.Map _tilescbc = null;
public anywheresoftware.b4a.objects.B4XCanvas.B4XRect _maprectpixels = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public b4a.example.x2utils _x2 = null;
public int _flipped_horizontally = 0;
public int _flipped_vertically = 0;
public int _flipped_diagonally_flag = 0;
public anywheresoftware.b4a.objects.StringUtils _su = null;
public anywheresoftware.b4a.randomaccessfile.CompressedStreams _cs = null;
public anywheresoftware.b4a.randomaccessfile.RandomAccessFile _raf = null;
public float _mapxtometer = 0f;
public float _mapytometer = 0f;
public anywheresoftware.b4a.objects.collections.Map _defaultcustomproperties = null;
public b4a.example.bitmapcreator _backgroundcolorbc = null;
public anywheresoftware.b4a.objects.B2AABB _mapaabb = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _mtargetview = null;
public b4a.example.bitmapcreator[] _targetviewbc = null;
public int _targetviewbcindex = 0;
public anywheresoftware.b4a.objects.B4XCanvas.B4XRect _reusetilesrect = null;
public anywheresoftware.b4a.objects.B2Vec2 _reusescreencenter = null;
public int _reusetiletop = 0;
public int _reusetileleft = 0;
public anywheresoftware.b4a.objects.B2Vec2 _lastdrawnscreencenterstarted = null;
public anywheresoftware.b4a.objects.B2Vec2 _lastdrawnscreencompleted = null;
public float _tilemapversion = 0f;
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
public static class _x2internaltileset{
public boolean IsInitialized;
public b4a.example.bitmapcreator TilesBC;
public int Margin;
public int Spacing;
public int Count;
public int TileWidth;
public int TileHeight;
public String Name;
public int Columns;
public int FirstGID;
public void Initialize() {
IsInitialized = true;
TilesBC = new b4a.example.bitmapcreator();
Margin = 0;
Spacing = 0;
Count = 0;
TileWidth = 0;
TileHeight = 0;
Name = "";
Columns = 0;
FirstGID = 0;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _x2internaltilelayer{
public boolean IsInitialized;
public String Name;
public b4a.example.x2tilemap._x2tile[] Tiles;
public void Initialize() {
IsInitialized = true;
Name = "";
Tiles = new b4a.example.x2tilemap._x2tile[0];
{
int d0 = Tiles.length;
for (int i0 = 0;i0 < d0;i0++) {
Tiles[i0] = new b4a.example.x2tilemap._x2tile();
}
}
;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _x2tileobjecttemplate{
public boolean IsInitialized;
public String Name;
public anywheresoftware.b4a.objects.collections.Map Props;
public anywheresoftware.b4a.objects.collections.Map CustomProps;
public anywheresoftware.b4a.objects.B2Fixture.B2FixtureDef FixtureDef;
public int Id;
public anywheresoftware.b4a.objects.B2Body.B2BodyDef BodyDef;
public boolean FirstTime;
public b4a.example.x2tilemap._x2objectslayer ObjectLayer;
public anywheresoftware.b4a.objects.B2Vec2 Position;
public String Tag;
public void Initialize() {
IsInitialized = true;
Name = "";
Props = new anywheresoftware.b4a.objects.collections.Map();
CustomProps = new anywheresoftware.b4a.objects.collections.Map();
FixtureDef = new anywheresoftware.b4a.objects.B2Fixture.B2FixtureDef();
Id = 0;
BodyDef = new anywheresoftware.b4a.objects.B2Body.B2BodyDef();
FirstTime = false;
ObjectLayer = new b4a.example.x2tilemap._x2objectslayer();
Position = new anywheresoftware.b4a.objects.B2Vec2();
Tag = "";
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _x2objectslayer{
public boolean IsInitialized;
public String Name;
public anywheresoftware.b4a.objects.collections.Map ObjectsById;
public anywheresoftware.b4a.objects.collections.Map ObjectsByName;
public void Initialize() {
IsInitialized = true;
Name = "";
ObjectsById = new anywheresoftware.b4a.objects.collections.Map();
ObjectsByName = new anywheresoftware.b4a.objects.collections.Map();
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _x2tile{
public boolean IsInitialized;
public b4a.example.bitmapcreator._compressedbc CBC;
public int TileIdentifier;
public void Initialize() {
IsInitialized = true;
CBC = new b4a.example.bitmapcreator._compressedbc();
TileIdentifier = 0;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 2;BA.debugLine="Private parser As JSONParser";
_parser = new anywheresoftware.b4a.objects.collections.JSONParser();
 //BA.debugLineNum = 3;BA.debugLine="Type X2InternalTileSet (TilesBC As BitmapCreator,";
;
 //BA.debugLineNum = 6;BA.debugLine="Type X2InternalTileLayer (Name As String, Tiles()";
;
 //BA.debugLineNum = 7;BA.debugLine="Type X2TileObjectTemplate (Name As String, Props";
;
 //BA.debugLineNum = 9;BA.debugLine="Type X2ObjectsLayer (Name As String, ObjectsById";
;
 //BA.debugLineNum = 10;BA.debugLine="Type X2Tile (CBC As CompressedBC, TileIdentifier";
;
 //BA.debugLineNum = 11;BA.debugLine="Private TileSets As Map";
_tilesets = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 12;BA.debugLine="Public TileWidthMeters As Float";
_tilewidthmeters = 0f;
 //BA.debugLineNum = 13;BA.debugLine="Public TileHeightMeters As Float";
_tileheightmeters = 0f;
 //BA.debugLineNum = 14;BA.debugLine="Private OriginalTileWidthPixels, OriginalTileHeig";
_originaltilewidthpixels = 0;
_originaltileheightpixels = 0;
 //BA.debugLineNum = 15;BA.debugLine="Private TileWidthPixels, TileHeightPixels As Int";
_tilewidthpixels = 0;
_tileheightpixels = 0;
 //BA.debugLineNum = 16;BA.debugLine="Private MetersToPixelsX, MetersToPixelsY As Float";
_meterstopixelsx = 0f;
_meterstopixelsy = 0f;
 //BA.debugLineNum = 17;BA.debugLine="Private MapBottomYOriginalPixels As Int";
_mapbottomyoriginalpixels = 0;
 //BA.debugLineNum = 18;BA.debugLine="Public TilesPerRow As Int";
_tilesperrow = 0;
 //BA.debugLineNum = 19;BA.debugLine="Public TilesPerColumn As Int";
_tilespercolumn = 0;
 //BA.debugLineNum = 20;BA.debugLine="Public SingleTileBC As BitmapCreator";
_singletilebc = new b4a.example.bitmapcreator();
 //BA.debugLineNum = 21;BA.debugLine="Public Layers As Map";
_layers = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 22;BA.debugLine="Private TilesCBC As Map";
_tilescbc = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 23;BA.debugLine="Private MapRectPixels As B4XRect";
_maprectpixels = new anywheresoftware.b4a.objects.B4XCanvas.B4XRect();
 //BA.debugLineNum = 24;BA.debugLine="Private xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 25;BA.debugLine="Private X2 As X2Utils";
_x2 = new b4a.example.x2utils();
 //BA.debugLineNum = 26;BA.debugLine="Private const FLIPPED_HORIZONTALLY = 0x80000000,";
_flipped_horizontally = ((int)0x80000000);
_flipped_vertically = ((int)0x40000000);
_flipped_diagonally_flag = ((int)0x20000000);
 //BA.debugLineNum = 27;BA.debugLine="Private su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 28;BA.debugLine="Private cs As CompressedStreams";
_cs = new anywheresoftware.b4a.randomaccessfile.CompressedStreams();
 //BA.debugLineNum = 29;BA.debugLine="Private raf As RandomAccessFile";
_raf = new anywheresoftware.b4a.randomaccessfile.RandomAccessFile();
 //BA.debugLineNum = 30;BA.debugLine="Public MapXToMeter, MapYToMeter As Float";
_mapxtometer = 0f;
_mapytometer = 0f;
 //BA.debugLineNum = 31;BA.debugLine="Private DefaultCustomProperties As Map";
_defaultcustomproperties = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 32;BA.debugLine="Private BackgroundColorBC As BitmapCreator";
_backgroundcolorbc = new b4a.example.bitmapcreator();
 //BA.debugLineNum = 33;BA.debugLine="Public MapAABB As B2AABB";
_mapaabb = new anywheresoftware.b4a.objects.B2AABB();
 //BA.debugLineNum = 34;BA.debugLine="Public mTargetView As B4XView";
_mtargetview = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 35;BA.debugLine="Private TargetViewBC(2) As BitmapCreator";
_targetviewbc = new b4a.example.bitmapcreator[(int) (2)];
{
int d0 = _targetviewbc.length;
for (int i0 = 0;i0 < d0;i0++) {
_targetviewbc[i0] = new b4a.example.bitmapcreator();
}
}
;
 //BA.debugLineNum = 36;BA.debugLine="Private TargetViewBCIndex As Int";
_targetviewbcindex = 0;
 //BA.debugLineNum = 37;BA.debugLine="Private ReuseTilesRect As B4XRect";
_reusetilesrect = new anywheresoftware.b4a.objects.B4XCanvas.B4XRect();
 //BA.debugLineNum = 38;BA.debugLine="Private ReuseScreenCenter As B2Vec2";
_reusescreencenter = new anywheresoftware.b4a.objects.B2Vec2();
 //BA.debugLineNum = 39;BA.debugLine="Private ReuseTileTop, ReuseTileLeft As Int";
_reusetiletop = 0;
_reusetileleft = 0;
 //BA.debugLineNum = 40;BA.debugLine="Private LastDrawnScreenCenterStarted, LastDrawnSc";
_lastdrawnscreencenterstarted = new anywheresoftware.b4a.objects.B2Vec2();
_lastdrawnscreencompleted = new anywheresoftware.b4a.objects.B2Vec2();
 //BA.debugLineNum = 41;BA.debugLine="Private TileMapVersion As Float";
_tilemapversion = 0f;
 //BA.debugLineNum = 42;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.collections.Map  _convertmaptowritablemapifneeded(anywheresoftware.b4a.objects.collections.Map _m) throws Exception{
 //BA.debugLineNum = 147;BA.debugLine="Private Sub ConvertMapToWritableMapIfNeeded (m As";
 //BA.debugLineNum = 159;BA.debugLine="Return m";
if (true) return _m;
 //BA.debugLineNum = 160;BA.debugLine="End Sub";
return null;
}
public String  _createbodydefandfixturedef(b4a.example.x2tilemap._x2tileobjecttemplate _template) throws Exception{
String _bodytype = "";
float _rotationdegrees = 0f;
anywheresoftware.b4a.objects.B2Shape.B2PolygonShape _polygon = null;
float _dx = 0f;
float _dy = 0f;
anywheresoftware.b4a.objects.B2Shape.B2ChainShape _chain = null;
anywheresoftware.b4a.objects.B2Shape.B2CircleShape _circle = null;
float _width = 0f;
float _radius = 0f;
anywheresoftware.b4a.objects.B2Shape.B2PolygonShape _rect = null;
float _height = 0f;
String _graphicfile = "";
String _graphicname = "";
 //BA.debugLineNum = 173;BA.debugLine="Private Sub CreateBodyDefAndFixtureDef(template As";
 //BA.debugLineNum = 174;BA.debugLine="Dim bodytype As String = GetCustomProperty(templa";
_bodytype = BA.ObjectToString(_getcustomproperty(_template,"body type"));
 //BA.debugLineNum = 175;BA.debugLine="If bodytype = \"dynamic\" Then";
if ((_bodytype).equals("dynamic")) { 
 //BA.debugLineNum = 176;BA.debugLine="template.BodyDef.BodyType = template.BodyDef.TYP";
_template.BodyDef /*anywheresoftware.b4a.objects.B2Body.B2BodyDef*/ .setBodyType(_template.BodyDef /*anywheresoftware.b4a.objects.B2Body.B2BodyDef*/ .TYPE_DYNAMIC);
 }else if((_bodytype).equals("kinematic")) { 
 //BA.debugLineNum = 178;BA.debugLine="template.BodyDef.BodyType = template.BodyDef.TYP";
_template.BodyDef /*anywheresoftware.b4a.objects.B2Body.B2BodyDef*/ .setBodyType(_template.BodyDef /*anywheresoftware.b4a.objects.B2Body.B2BodyDef*/ .TYPE_KINEMATIC);
 }else {
 //BA.debugLineNum = 181;BA.debugLine="template.CustomProps.Put(\"angle interval\", 1)";
_template.CustomProps /*anywheresoftware.b4a.objects.collections.Map*/ .Put((Object)("angle interval"),(Object)(1));
 };
 //BA.debugLineNum = 183;BA.debugLine="template.BodyDef.Position = template.Position";
_template.BodyDef /*anywheresoftware.b4a.objects.B2Body.B2BodyDef*/ .setPosition(_template.Position /*anywheresoftware.b4a.objects.B2Vec2*/ );
 //BA.debugLineNum = 184;BA.debugLine="Dim RotationDegrees As Float = template.Props.Get";
_rotationdegrees = (float)(BA.ObjectToNumber(_template.Props /*anywheresoftware.b4a.objects.collections.Map*/ .Get((Object)("rotation"))));
 //BA.debugLineNum = 185;BA.debugLine="template.BodyDef.Angle = X2.DegreesToB2Angle(Rota";
_template.BodyDef /*anywheresoftware.b4a.objects.B2Body.B2BodyDef*/ .setAngle(_x2._degreestob2angle /*float*/ ((int) (_rotationdegrees)));
 //BA.debugLineNum = 186;BA.debugLine="template.BodyDef.AllowSleep = GetCustomProperty(t";
_template.BodyDef /*anywheresoftware.b4a.objects.B2Body.B2BodyDef*/ .setAllowSleep(BA.ObjectToBoolean(_getcustomproperty(_template,"allow sleep")));
 //BA.debugLineNum = 187;BA.debugLine="template.BodyDef.FixedRotation = GetCustomPropert";
_template.BodyDef /*anywheresoftware.b4a.objects.B2Body.B2BodyDef*/ .setFixedRotation(BA.ObjectToBoolean(_getcustomproperty(_template,"fixed rotation")));
 //BA.debugLineNum = 188;BA.debugLine="template.BodyDef.GravityScale = GetCustomProperty";
_template.BodyDef /*anywheresoftware.b4a.objects.B2Body.B2BodyDef*/ .setGravityScale((float)(BA.ObjectToNumber(_getcustomproperty(_template,"gravity scale"))));
 //BA.debugLineNum = 189;BA.debugLine="If template.Props.ContainsKey(\"polygon\") Then";
if (_template.Props /*anywheresoftware.b4a.objects.collections.Map*/ .ContainsKey((Object)("polygon"))) { 
 //BA.debugLineNum = 190;BA.debugLine="Dim polygon As B2PolygonShape";
_polygon = new anywheresoftware.b4a.objects.B2Shape.B2PolygonShape();
 //BA.debugLineNum = 191;BA.debugLine="polygon.Initialize";
_polygon.Initialize();
 //BA.debugLineNum = 192;BA.debugLine="polygon.Set(ListOfMapCoordinatesToListOfLocalVec";
_polygon.Set(_listofmapcoordinatestolistoflocalvecs((anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_template.Props /*anywheresoftware.b4a.objects.collections.Map*/ .Get((Object)("polygon")))),(float) (0),(float) (0)));
 //BA.debugLineNum = 193;BA.debugLine="X2.GetShapeWidthAndHeight(polygon)";
_x2._getshapewidthandheight /*anywheresoftware.b4a.objects.B2Vec2*/ ((anywheresoftware.b4a.objects.B2Shape.ConcreteB2Shape) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B2Shape.ConcreteB2Shape(), (org.jbox2d.collision.shapes.Shape)(_polygon.getObject())));
 //BA.debugLineNum = 194;BA.debugLine="Dim dx As Float = X2.ShapeAABB.Center.X";
_dx = _x2._shapeaabb /*anywheresoftware.b4a.objects.B2AABB*/ .getCenter().getX();
 //BA.debugLineNum = 195;BA.debugLine="Dim dy As Float = X2.ShapeAABB.Center.Y";
_dy = _x2._shapeaabb /*anywheresoftware.b4a.objects.B2AABB*/ .getCenter().getY();
 //BA.debugLineNum = 196;BA.debugLine="polygon.Set(ListOfMapCoordinatesToListOfLocalVec";
_polygon.Set(_listofmapcoordinatestolistoflocalvecs((anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_template.Props /*anywheresoftware.b4a.objects.collections.Map*/ .Get((Object)("polygon")))),(float) (-_dx),(float) (-_dy)));
 //BA.debugLineNum = 199;BA.debugLine="template.BodyDef.Position.AddToThis(X2.CreateVec";
_template.BodyDef /*anywheresoftware.b4a.objects.B2Body.B2BodyDef*/ .getPosition().AddToThis(_x2._createvec2 /*anywheresoftware.b4a.objects.B2Vec2*/ ((float) (_dy*__c.SinD(_rotationdegrees)+_dx*__c.CosD(_rotationdegrees)),(float) (_dy*__c.CosD(_rotationdegrees)-_dx*__c.SinD(_rotationdegrees))));
 //BA.debugLineNum = 201;BA.debugLine="template.FixtureDef.Shape = polygon";
_template.FixtureDef /*anywheresoftware.b4a.objects.B2Fixture.B2FixtureDef*/ .setShape((org.jbox2d.collision.shapes.Shape)(_polygon.getObject()));
 }else if(_template.Props /*anywheresoftware.b4a.objects.collections.Map*/ .ContainsKey((Object)("polyline"))) { 
 //BA.debugLineNum = 203;BA.debugLine="Dim chain As B2ChainShape";
_chain = new anywheresoftware.b4a.objects.B2Shape.B2ChainShape();
 //BA.debugLineNum = 204;BA.debugLine="chain.Initialize";
_chain.Initialize();
 //BA.debugLineNum = 205;BA.debugLine="chain.CreateChain(ListOfMapCoordinatesToListOfLo";
_chain.CreateChain(_listofmapcoordinatestolistoflocalvecs((anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_template.Props /*anywheresoftware.b4a.objects.collections.Map*/ .Get((Object)("polyline")))),(float) (0),(float) (0)));
 //BA.debugLineNum = 206;BA.debugLine="template.FixtureDef.Shape = chain";
_template.FixtureDef /*anywheresoftware.b4a.objects.B2Fixture.B2FixtureDef*/ .setShape((org.jbox2d.collision.shapes.Shape)(_chain.getObject()));
 }else if((_template.Props /*anywheresoftware.b4a.objects.collections.Map*/ .GetDefault((Object)("ellipse"),(Object)(__c.False))).equals((Object)(__c.True))) { 
 //BA.debugLineNum = 208;BA.debugLine="Dim circle As B2CircleShape";
_circle = new anywheresoftware.b4a.objects.B2Shape.B2CircleShape();
 //BA.debugLineNum = 209;BA.debugLine="Dim width As Float = template.Props.Get(\"width\")";
_width = (float)(BA.ObjectToNumber(_template.Props /*anywheresoftware.b4a.objects.collections.Map*/ .Get((Object)("width"))));
 //BA.debugLineNum = 210;BA.debugLine="Dim radius As Float = width * MapXToMeter / 2";
_radius = (float) (_width*_mapxtometer/(double)2);
 //BA.debugLineNum = 211;BA.debugLine="circle.Initialize(radius)";
_circle.Initialize(_radius);
 //BA.debugLineNum = 212;BA.debugLine="template.BodyDef.Position.AddToThis(X2.CreateVec";
_template.BodyDef /*anywheresoftware.b4a.objects.B2Body.B2BodyDef*/ .getPosition().AddToThis(_x2._createvec2 /*anywheresoftware.b4a.objects.B2Vec2*/ (_radius,(float) (-_radius)));
 //BA.debugLineNum = 213;BA.debugLine="template.FixtureDef.Shape = circle";
_template.FixtureDef /*anywheresoftware.b4a.objects.B2Fixture.B2FixtureDef*/ .setShape((org.jbox2d.collision.shapes.Shape)(_circle.getObject()));
 }else {
 //BA.debugLineNum = 215;BA.debugLine="Dim rect As B2PolygonShape";
_rect = new anywheresoftware.b4a.objects.B2Shape.B2PolygonShape();
 //BA.debugLineNum = 216;BA.debugLine="rect.Initialize";
_rect.Initialize();
 //BA.debugLineNum = 217;BA.debugLine="Dim width As Float = template.Props.Get(\"width\")";
_width = (float) ((double)(BA.ObjectToNumber(_template.Props /*anywheresoftware.b4a.objects.collections.Map*/ .Get((Object)("width"))))*_mapxtometer);
 //BA.debugLineNum = 218;BA.debugLine="Dim height As Float = template.Props.Get(\"height";
_height = (float) ((double)(BA.ObjectToNumber(_template.Props /*anywheresoftware.b4a.objects.collections.Map*/ .Get((Object)("height"))))*_mapytometer);
 //BA.debugLineNum = 220;BA.debugLine="template.BodyDef.Position.AddToThis(X2.CreateVec";
_template.BodyDef /*anywheresoftware.b4a.objects.B2Body.B2BodyDef*/ .getPosition().AddToThis(_x2._createvec2 /*anywheresoftware.b4a.objects.B2Vec2*/ ((float) (-_height/(double)2*__c.SinD(_rotationdegrees)+_width/(double)2*__c.CosD(_rotationdegrees)),(float) (-_height/(double)2*__c.CosD(_rotationdegrees)+-_width/(double)2*__c.SinD(_rotationdegrees))));
 //BA.debugLineNum = 222;BA.debugLine="rect.SetAsBox(width / 2, height / 2)";
_rect.SetAsBox((float) (_width/(double)2),(float) (_height/(double)2));
 //BA.debugLineNum = 223;BA.debugLine="template.FixtureDef.Shape = rect";
_template.FixtureDef /*anywheresoftware.b4a.objects.B2Fixture.B2FixtureDef*/ .setShape((org.jbox2d.collision.shapes.Shape)(_rect.getObject()));
 };
 //BA.debugLineNum = 225;BA.debugLine="Dim GraphicFile As String = GetCustomProperty(tem";
_graphicfile = BA.ObjectToString(_getcustomproperty(_template,"graphic file 1"));
 //BA.debugLineNum = 226;BA.debugLine="Dim GraphicName As String = GetCustomProperty(tem";
_graphicname = BA.ObjectToString(_getcustomproperty(_template,"graphic name"));
 //BA.debugLineNum = 227;BA.debugLine="If GraphicFile <> \"\" Then";
if ((_graphicfile).equals("") == false) { 
 //BA.debugLineNum = 228;BA.debugLine="If GraphicName <> \"\" Then";
if ((_graphicname).equals("") == false) { 
 //BA.debugLineNum = 229;BA.debugLine="Log(\"Both 'graphic name' and 'graphic file' are";
__c.LogImpl("956819768","Both 'graphic name' and 'graphic file' are set. 'graphic name' is ignored.",0);
 };
 //BA.debugLineNum = 231;BA.debugLine="GraphicName = LoadGraphicForShape(template.Fixtu";
_graphicname = _loadgraphicforshape(_template.FixtureDef /*anywheresoftware.b4a.objects.B2Fixture.B2FixtureDef*/ .getShape(),_graphicfile,_template);
 //BA.debugLineNum = 233;BA.debugLine="template.CustomProps.Put(\"graphic name\", Graphic";
_template.CustomProps /*anywheresoftware.b4a.objects.collections.Map*/ .Put((Object)("graphic name"),(Object)(_graphicname));
 };
 //BA.debugLineNum = 235;BA.debugLine="template.FixtureDef.Density = GetCustomProperty(t";
_template.FixtureDef /*anywheresoftware.b4a.objects.B2Fixture.B2FixtureDef*/ .setDensity((float)(BA.ObjectToNumber(_getcustomproperty(_template,"density"))));
 //BA.debugLineNum = 236;BA.debugLine="template.FixtureDef.SetFilterBits(GetCustomProper";
_template.FixtureDef /*anywheresoftware.b4a.objects.B2Fixture.B2FixtureDef*/ .SetFilterBits((int)(BA.ObjectToNumber(_getcustomproperty(_template,"category bits"))),(int)(BA.ObjectToNumber(_getcustomproperty(_template,"mask bits"))));
 //BA.debugLineNum = 237;BA.debugLine="template.FixtureDef.Friction = GetCustomProperty(";
_template.FixtureDef /*anywheresoftware.b4a.objects.B2Fixture.B2FixtureDef*/ .setFriction((float)(BA.ObjectToNumber(_getcustomproperty(_template,"friction"))));
 //BA.debugLineNum = 238;BA.debugLine="template.FixtureDef.IsSensor = GetCustomProperty(";
_template.FixtureDef /*anywheresoftware.b4a.objects.B2Fixture.B2FixtureDef*/ .setIsSensor(BA.ObjectToBoolean(_getcustomproperty(_template,"is sensor")));
 //BA.debugLineNum = 239;BA.debugLine="template.FixtureDef.Restitution = GetCustomProper";
_template.FixtureDef /*anywheresoftware.b4a.objects.B2Fixture.B2FixtureDef*/ .setRestitution((float)(BA.ObjectToNumber(_getcustomproperty(_template,"restitution"))));
 //BA.debugLineNum = 240;BA.debugLine="End Sub";
return "";
}
public b4a.example.x2bodywrapper  _createobject(b4a.example.x2tilemap._x2tileobjecttemplate _template) throws Exception{
b4a.example.x2tilemap._x2tileobjecttemplate _sourcetemplate = null;
int _copyid = 0;
b4a.example.x2bodywrapper _bw = null;
 //BA.debugLineNum = 327;BA.debugLine="Public Sub CreateObject (Template As X2TileObjectT";
 //BA.debugLineNum = 328;BA.debugLine="Template.FirstTime = False";
_template.FirstTime /*boolean*/  = __c.False;
 //BA.debugLineNum = 329;BA.debugLine="Dim SourceTemplate As X2TileObjectTemplate = Temp";
_sourcetemplate = _template;
 //BA.debugLineNum = 330;BA.debugLine="Dim CopyId As Int = GetCustomProperty(Template, \"";
_copyid = (int)(BA.ObjectToNumber(_getcustomproperty(_template,"copy from id")));
 //BA.debugLineNum = 331;BA.debugLine="If CopyId > 0 Then";
if (_copyid>0) { 
 //BA.debugLineNum = 332;BA.debugLine="SourceTemplate = Template.ObjectLayer.ObjectsByI";
_sourcetemplate = (b4a.example.x2tilemap._x2tileobjecttemplate)(_template.ObjectLayer /*b4a.example.x2tilemap._x2objectslayer*/ .ObjectsById /*anywheresoftware.b4a.objects.collections.Map*/ .Get((Object)(_copyid)));
 //BA.debugLineNum = 333;BA.debugLine="SourceTemplate.BodyDef.Position = Template.Posit";
_sourcetemplate.BodyDef /*anywheresoftware.b4a.objects.B2Body.B2BodyDef*/ .setPosition(_template.Position /*anywheresoftware.b4a.objects.B2Vec2*/ );
 };
 //BA.debugLineNum = 335;BA.debugLine="Dim bw As X2BodyWrapper = X2.CreateBodyAndWrapper";
_bw = _x2._createbodyandwrapper /*b4a.example.x2bodywrapper*/ (_sourcetemplate.BodyDef /*anywheresoftware.b4a.objects.B2Body.B2BodyDef*/ ,__c.Null,_template.Name /*String*/ );
 //BA.debugLineNum = 336;BA.debugLine="bw.GraphicName = GetCustomProperty(SourceTemplate";
_bw._setgraphicname /*String*/ (BA.ObjectToString(_getcustomproperty(_sourcetemplate,"graphic name")));
 //BA.debugLineNum = 337;BA.debugLine="bw.DestroyIfInvisible = GetCustomProperty(SourceT";
_bw._destroyifinvisible /*boolean*/  = BA.ObjectToBoolean(_getcustomproperty(_sourcetemplate,"destroy if invisible"));
 //BA.debugLineNum = 338;BA.debugLine="bw.SwitchFrameIntervalMs = GetCustomProperty(Sour";
_bw._switchframeintervalms /*int*/  = (int)(BA.ObjectToNumber(_getcustomproperty(_sourcetemplate,"switch frame interval (ms)")));
 //BA.debugLineNum = 339;BA.debugLine="bw.TimeToLiveMs = GetCustomProperty(SourceTemplat";
_bw._timetolivems /*float*/  = (float)(BA.ObjectToNumber(_getcustomproperty(_sourcetemplate,"time to live (ms)")));
 //BA.debugLineNum = 340;BA.debugLine="bw.TickIfInvisible = GetCustomProperty(SourceTemp";
_bw._tickifinvisible /*boolean*/  = BA.ObjectToBoolean(_getcustomproperty(_sourcetemplate,"tick if invisible"));
 //BA.debugLineNum = 341;BA.debugLine="bw.Id = Template.Id";
_bw._id /*int*/  = _template.Id /*int*/ ;
 //BA.debugLineNum = 342;BA.debugLine="bw.DrawFirst = GetCustomProperty(SourceTemplate,";
_bw._drawfirst /*boolean*/  = BA.ObjectToBoolean(_getcustomproperty(_sourcetemplate,"draw first"));
 //BA.debugLineNum = 343;BA.debugLine="bw.DrawLast = GetCustomProperty(SourceTemplate, \"";
_bw._drawlast /*boolean*/  = BA.ObjectToBoolean(_getcustomproperty(_sourcetemplate,"draw last"));
 //BA.debugLineNum = 344;BA.debugLine="bw.Tag = Template.Tag";
_bw._tag /*Object*/  = (Object)(_template.Tag /*String*/ );
 //BA.debugLineNum = 345;BA.debugLine="bw.TemplateCustomProperties = Template.CustomProp";
_bw._templatecustomproperties /*anywheresoftware.b4a.objects.collections.Map*/  = _template.CustomProps /*anywheresoftware.b4a.objects.collections.Map*/ ;
 //BA.debugLineNum = 346;BA.debugLine="If SourceTemplate.FixtureDef.Shape.IsInitialized";
if (_sourcetemplate.FixtureDef /*anywheresoftware.b4a.objects.B2Fixture.B2FixtureDef*/ .getShape().IsInitialized()==__c.False) { 
 //BA.debugLineNum = 347;BA.debugLine="Log(\"ERROR: Shape is not initialized. Make sure";
__c.LogImpl("957278484","ERROR: Shape is not initialized. Make sure to call PrepareObjectsDef.",0);
 };
 //BA.debugLineNum = 349;BA.debugLine="bw.Body.CreateFixture(SourceTemplate.FixtureDef)";
_bw._body /*anywheresoftware.b4a.objects.B2Body*/ .CreateFixture(_sourcetemplate.FixtureDef /*anywheresoftware.b4a.objects.B2Fixture.B2FixtureDef*/ );
 //BA.debugLineNum = 350;BA.debugLine="Return bw";
if (true) return _bw;
 //BA.debugLineNum = 351;BA.debugLine="End Sub";
return null;
}
public b4a.example.x2bodywrapper  _createobject2(String _objectlayer,int _id) throws Exception{
 //BA.debugLineNum = 354;BA.debugLine="Public Sub CreateObject2 (ObjectLayer As String, I";
 //BA.debugLineNum = 355;BA.debugLine="Return CreateObject(GetObjectTemplate(ObjectLayer";
if (true) return _createobject(_getobjecttemplate(_objectlayer,_id));
 //BA.debugLineNum = 356;BA.debugLine="End Sub";
return null;
}
public b4a.example.x2bodywrapper  _createobject2byname(String _objectlayer,String _name) throws Exception{
 //BA.debugLineNum = 359;BA.debugLine="Public Sub CreateObject2ByName (ObjectLayer As Str";
 //BA.debugLineNum = 360;BA.debugLine="Return CreateObject(GetObjectTemplateByName(Objec";
if (true) return _createobject(_getobjecttemplatebyname(_objectlayer,_name));
 //BA.debugLineNum = 361;BA.debugLine="End Sub";
return null;
}
public String  _draw(anywheresoftware.b4a.objects.collections.List _layersnames,anywheresoftware.b4a.objects.B2AABB _drawaabb,anywheresoftware.b4a.objects.collections.List _tasks) throws Exception{
anywheresoftware.b4a.objects.B4XCanvas.B4XRect _drawrect = null;
b4a.example.bitmapcreator _targetbc = null;
b4a.example.bitmapcreator._drawtask _backgroundtask = null;
int _startleftpixels = 0;
int _starttoppixels = 0;
int _starttilex = 0;
int _endtilex = 0;
int _starttiley = 0;
int _endtiley = 0;
boolean _drewprevious = false;
String _layername = "";
b4a.example.x2tilemap._x2internaltilelayer _layer = null;
int _y = 0;
int _movingleftpixels = 0;
int _movingtoppixels = 0;
boolean _testreuse = false;
int _x = 0;
b4a.example.x2tilemap._x2tile _t = null;
b4a.example.bitmapcreator._drawtask _dt = null;
 //BA.debugLineNum = 518;BA.debugLine="Public Sub Draw (LayersNames As List, DrawAABB As";
 //BA.debugLineNum = 519;BA.debugLine="Dim DrawRect As B4XRect";
_drawrect = new anywheresoftware.b4a.objects.B4XCanvas.B4XRect();
 //BA.debugLineNum = 520;BA.debugLine="DrawRect.Initialize(Round(DrawAABB.BottomLeft.X *";
_drawrect.Initialize((float) (__c.Round(_drawaabb.getBottomLeft().getX()*_meterstopixelsx)),(float) (_maprectpixels.getBottom()-__c.Round(_drawaabb.getTopRight().getY()*_meterstopixelsy)),(float) (0),(float) (0));
 //BA.debugLineNum = 521;BA.debugLine="TargetViewBCIndex = (TargetViewBCIndex + 1) Mod 2";
_targetviewbcindex = (int) ((_targetviewbcindex+1)%2);
 //BA.debugLineNum = 522;BA.debugLine="Dim TargetBC As BitmapCreator = TargetViewBC(Targ";
_targetbc = _targetviewbc[_targetviewbcindex];
 //BA.debugLineNum = 523;BA.debugLine="If TargetBC.IsInitialized = False Then";
if (_targetbc.IsInitialized()==__c.False) { 
 //BA.debugLineNum = 524;BA.debugLine="TargetBC.Initialize(X2.MainBC.mWidth, X2.MainBC.";
_targetbc._initialize(ba,_x2._mainbc /*b4a.example.bitmapcreator*/ ._mwidth,_x2._mainbc /*b4a.example.bitmapcreator*/ ._mheight);
 };
 //BA.debugLineNum = 526;BA.debugLine="DrawRect.Width = TargetBC.mWidth";
_drawrect.setWidth((float) (_targetbc._mwidth));
 //BA.debugLineNum = 527;BA.debugLine="DrawRect.Height = TargetBC.mHeight";
_drawrect.setHeight((float) (_targetbc._mheight));
 //BA.debugLineNum = 528;BA.debugLine="Dim backgroundtask As DrawTask = TargetViewBC(Tar";
_backgroundtask = _targetviewbc[_targetviewbcindex]._createdrawtask((Object)(_backgroundcolorbc),_backgroundcolorbc._targetrect,(int) (0),(int) (0),__c.True);
 //BA.debugLineNum = 529;BA.debugLine="backgroundtask.TargetBC = TargetViewBC(TargetView";
_backgroundtask.TargetBC = _targetviewbc[_targetviewbcindex];
 //BA.debugLineNum = 530;BA.debugLine="Tasks.Add(backgroundtask)";
_tasks.Add((Object)(_backgroundtask));
 //BA.debugLineNum = 531;BA.debugLine="Dim StartLeftPixels As Int = DrawRect.Left";
_startleftpixels = (int) (_drawrect.getLeft());
 //BA.debugLineNum = 532;BA.debugLine="StartLeftPixels = - (StartLeftPixels Mod TileWidt";
_startleftpixels = (int) (-(_startleftpixels%_tilewidthpixels));
 //BA.debugLineNum = 533;BA.debugLine="Dim StartTopPixels As Int = DrawRect.Top";
_starttoppixels = (int) (_drawrect.getTop());
 //BA.debugLineNum = 534;BA.debugLine="StartTopPixels =  - (StartTopPixels Mod TileHeigh";
_starttoppixels = (int) (-(_starttoppixels%_tileheightpixels));
 //BA.debugLineNum = 535;BA.debugLine="Dim StartTileX As Int =  DrawRect.Left / TileWidt";
_starttilex = (int) (_drawrect.getLeft()/(double)_tilewidthpixels);
 //BA.debugLineNum = 536;BA.debugLine="Dim EndTileX As Int = DrawRect.Right / TileWidthP";
_endtilex = (int) (_drawrect.getRight()/(double)_tilewidthpixels);
 //BA.debugLineNum = 537;BA.debugLine="Dim StartTileY As Int = DrawRect.Top / TileHeight";
_starttiley = (int) (_drawrect.getTop()/(double)_tileheightpixels);
 //BA.debugLineNum = 538;BA.debugLine="Dim EndTileY As Int = DrawRect.Bottom / TileHeigh";
_endtiley = (int) (_drawrect.getBottom()/(double)_tileheightpixels);
 //BA.debugLineNum = 539;BA.debugLine="If ReuseScreenCenter.Equals(LastDrawnScreenComple";
if (_reusescreencenter.Equals(_lastdrawnscreencompleted)==__c.False) { 
 //BA.debugLineNum = 540;BA.debugLine="ReuseTilesRect.Bottom = -1";
_reusetilesrect.setBottom((float) (-1));
 };
 //BA.debugLineNum = 542;BA.debugLine="Dim DrewPrevious As Boolean";
_drewprevious = false;
 //BA.debugLineNum = 543;BA.debugLine="For Each LayerName As String In LayersNames";
{
final anywheresoftware.b4a.BA.IterableList group25 = _layersnames;
final int groupLen25 = group25.getSize()
;int index25 = 0;
;
for (; index25 < groupLen25;index25++){
_layername = BA.ObjectToString(group25.Get(index25));
 //BA.debugLineNum = 544;BA.debugLine="Dim Layer As X2InternalTileLayer = Layers.Get(La";
_layer = (b4a.example.x2tilemap._x2internaltilelayer)(_layers.Get((Object)(_layername)));
 //BA.debugLineNum = 545;BA.debugLine="For y = StartTileY To EndTileY";
{
final int step27 = 1;
final int limit27 = _endtiley;
_y = _starttiley ;
for (;_y <= limit27 ;_y = _y + step27 ) {
 //BA.debugLineNum = 546;BA.debugLine="Dim MovingLeftPixels As Int = StartLeftPixels";
_movingleftpixels = _startleftpixels;
 //BA.debugLineNum = 547;BA.debugLine="Dim MovingTopPixels As Int = StartTopPixels + (";
_movingtoppixels = (int) (_starttoppixels+(_y-_starttiley)*_tileheightpixels);
 //BA.debugLineNum = 548;BA.debugLine="Dim TestReuse As Boolean = y >= ReuseTilesRect.";
_testreuse = _y>=_reusetilesrect.getTop() && _y<=_reusetilesrect.getBottom();
 //BA.debugLineNum = 549;BA.debugLine="For x = StartTileX To EndTileX";
{
final int step31 = 1;
final int limit31 = _endtilex;
_x = _starttilex ;
for (;_x <= limit31 ;_x = _x + step31 ) {
 //BA.debugLineNum = 550;BA.debugLine="If TestReuse And x >= ReuseTilesRect.Left And";
if (_testreuse && _x>=_reusetilesrect.getLeft() && _x<_reusetilesrect.getRight()-1) { 
 //BA.debugLineNum = 551;BA.debugLine="If DrewPrevious = False Then";
if (_drewprevious==__c.False) { 
 //BA.debugLineNum = 552;BA.debugLine="DrewPrevious = True";
_drewprevious = __c.True;
 //BA.debugLineNum = 553;BA.debugLine="DrawPrevious(x, y, MovingLeftPixels, MovingT";
_drawprevious(_x,_y,_movingleftpixels,_movingtoppixels,_targetbc,_tasks);
 };
 //BA.debugLineNum = 555;BA.debugLine="x = ReuseTilesRect.Right";
_x = (int) (_reusetilesrect.getRight());
 //BA.debugLineNum = 556;BA.debugLine="MovingLeftPixels = StartLeftPixels + TileWidt";
_movingleftpixels = (int) (_startleftpixels+_tilewidthpixels*(_x-_starttilex+1));
 //BA.debugLineNum = 557;BA.debugLine="Continue";
if (true) continue;
 }else if(_x>=0 && _x<_tilesperrow && _y>=0 && _y<_tilespercolumn) { 
 //BA.debugLineNum = 559;BA.debugLine="Dim t As X2Tile = GetTileFromTileLayer(x, y,";
_t = _gettilefromtilelayer(_x,_y,_layer);
 //BA.debugLineNum = 560;BA.debugLine="If t <> Null Then";
if (_t!= null) { 
 //BA.debugLineNum = 561;BA.debugLine="Dim dt As DrawTask = TargetBC.CreateDrawTask";
_dt = _targetbc._createdrawtask((Object)(_t.CBC /*b4a.example.bitmapcreator._compressedbc*/ ),_t.CBC /*b4a.example.bitmapcreator._compressedbc*/ .TargetRect,_movingleftpixels,_movingtoppixels,__c.True);
 //BA.debugLineNum = 562;BA.debugLine="dt.IsCompressedSource = True";
_dt.IsCompressedSource = __c.True;
 //BA.debugLineNum = 563;BA.debugLine="dt.TargetBC = TargetBC";
_dt.TargetBC = _targetbc;
 //BA.debugLineNum = 564;BA.debugLine="Tasks.Add(dt)";
_tasks.Add((Object)(_dt));
 };
 };
 //BA.debugLineNum = 567;BA.debugLine="MovingLeftPixels = MovingLeftPixels + TileWidt";
_movingleftpixels = (int) (_movingleftpixels+_tilewidthpixels);
 }
};
 }
};
 }
};
 //BA.debugLineNum = 571;BA.debugLine="If EndTileY - StartTileY > 3 And EndTileX - Start";
if (_endtiley-_starttiley>3 && _endtilex-_starttilex>3) { 
 //BA.debugLineNum = 572;BA.debugLine="ReuseTileLeft = StartLeftPixels + TileWidthPixel";
_reusetileleft = (int) (_startleftpixels+_tilewidthpixels);
 //BA.debugLineNum = 573;BA.debugLine="ReuseTileTop = StartTopPixels + TileHeightPixels";
_reusetiletop = (int) (_starttoppixels+_tileheightpixels);
 //BA.debugLineNum = 574;BA.debugLine="ReuseTilesRect.Initialize(StartTileX + 1, StartT";
_reusetilesrect.Initialize((float) (_starttilex+1),(float) (_starttiley+1),(float) (_endtilex-1),(float) (_endtiley-1));
 //BA.debugLineNum = 575;BA.debugLine="ReuseScreenCenter = LastDrawnScreenCenterStarted";
_reusescreencenter = _lastdrawnscreencenterstarted.CreateCopy();
 }else {
 //BA.debugLineNum = 577;BA.debugLine="ReuseTilesRect.Initialize(-1, -1, -1, -1)";
_reusetilesrect.Initialize((float) (-1),(float) (-1),(float) (-1),(float) (-1));
 };
 //BA.debugLineNum = 579;BA.debugLine="End Sub";
return "";
}
public String  _drawingcomplete() throws Exception{
 //BA.debugLineNum = 496;BA.debugLine="Public Sub DrawingComplete";
 //BA.debugLineNum = 497;BA.debugLine="If TargetViewBC(TargetViewBCIndex).IsInitialized";
if (_targetviewbc[_targetviewbcindex].IsInitialized()==__c.False) { 
if (true) return "";};
 //BA.debugLineNum = 498;BA.debugLine="If LastDrawnScreenCompleted.Equals(LastDrawnScree";
if (_lastdrawnscreencompleted.Equals(_lastdrawnscreencenterstarted)) { 
if (true) return "";};
 //BA.debugLineNum = 499;BA.debugLine="LastDrawnScreenCompleted = LastDrawnScreenCenterS";
_lastdrawnscreencompleted = _lastdrawnscreencenterstarted.CreateCopy();
 //BA.debugLineNum = 500;BA.debugLine="X2.SetBitmapWithFitOrFill(mTargetView, TargetView";
_x2._setbitmapwithfitorfill /*String*/ (_mtargetview,_targetviewbc[_targetviewbcindex]._getbitmap());
 //BA.debugLineNum = 501;BA.debugLine="End Sub";
return "";
}
public String  _drawprevious(int _x,int _y,int _targetleft,int _targettop,b4a.example.bitmapcreator _targetbc,anywheresoftware.b4a.objects.collections.List _tasks) throws Exception{
b4a.example.bitmapcreator _previousbc = null;
int _dx = 0;
int _dy = 0;
anywheresoftware.b4a.objects.B4XCanvas.B4XRect _rect = null;
b4a.example.bitmapcreator._drawtask _dt = null;
 //BA.debugLineNum = 581;BA.debugLine="Private Sub DrawPrevious (x As Int, y As Int, Targ";
 //BA.debugLineNum = 582;BA.debugLine="Dim PreviousBC As BitmapCreator = TargetViewBC((T";
_previousbc = _targetviewbc[(int) ((_targetviewbcindex+1)%2)];
 //BA.debugLineNum = 583;BA.debugLine="Dim dx As Int = x - ReuseTilesRect.Left";
_dx = (int) (_x-_reusetilesrect.getLeft());
 //BA.debugLineNum = 584;BA.debugLine="Dim dy As Int = y - ReuseTilesRect.Top";
_dy = (int) (_y-_reusetilesrect.getTop());
 //BA.debugLineNum = 586;BA.debugLine="Dim rect As B4XRect";
_rect = new anywheresoftware.b4a.objects.B4XCanvas.B4XRect();
 //BA.debugLineNum = 587;BA.debugLine="rect.Initialize(ReuseTileLeft + dx * TileWidthPix";
_rect.Initialize((float) (_reusetileleft+_dx*_tilewidthpixels),(float) (_reusetiletop+_dy*_tileheightpixels),(float) (0),(float) (0));
 //BA.debugLineNum = 588;BA.debugLine="rect.Width = (ReuseTilesRect.Width + 1 - dx) * Ti";
_rect.setWidth((float) ((_reusetilesrect.getWidth()+1-_dx)*_tilewidthpixels));
 //BA.debugLineNum = 589;BA.debugLine="rect.Height = (ReuseTilesRect.Height + 1 - dy) *";
_rect.setHeight((float) ((_reusetilesrect.getHeight()+1-_dy)*_tileheightpixels));
 //BA.debugLineNum = 591;BA.debugLine="Dim dt As DrawTask = TargetBC.CreateDrawTask(Prev";
_dt = _targetbc._createdrawtask((Object)(_previousbc),_rect,_targetleft,_targettop,__c.True);
 //BA.debugLineNum = 592;BA.debugLine="dt.TargetBC = TargetBC";
_dt.TargetBC = _targetbc;
 //BA.debugLineNum = 593;BA.debugLine="Tasks.Add(dt)";
_tasks.Add((Object)(_dt));
 //BA.debugLineNum = 594;BA.debugLine="End Sub";
return "";
}
public boolean  _drawscreen(anywheresoftware.b4a.objects.collections.List _layersnames,anywheresoftware.b4a.objects.collections.List _tasks) throws Exception{
anywheresoftware.b4a.objects.B2Vec2 _drawcenter = null;
 //BA.debugLineNum = 506;BA.debugLine="Public Sub DrawScreen (LayersNames As List, Tasks";
 //BA.debugLineNum = 507;BA.debugLine="If X2.gs.ShouldDraw = False Then Return False";
if (_x2._gs /*b4a.example.x2utils._x2gamestep*/ .ShouldDraw /*boolean*/ ==__c.False) { 
if (true) return __c.False;};
 //BA.debugLineNum = 508;BA.debugLine="Dim DrawCenter As B2Vec2 = X2.ScreenAABB.Center";
_drawcenter = _x2._screenaabb /*anywheresoftware.b4a.objects.B2AABB*/ .getCenter();
 //BA.debugLineNum = 509;BA.debugLine="If DrawCenter.Equals(LastDrawnScreenCenterStarted";
if (_drawcenter.Equals(_lastdrawnscreencenterstarted) || _drawcenter.Equals(_lastdrawnscreencompleted)) { 
if (true) return __c.False;};
 //BA.debugLineNum = 510;BA.debugLine="LastDrawnScreenCenterStarted = DrawCenter.CreateC";
_lastdrawnscreencenterstarted = _drawcenter.CreateCopy();
 //BA.debugLineNum = 511;BA.debugLine="Draw(LayersNames, X2.ScreenAABB, Tasks)";
_draw(_layersnames,_x2._screenaabb /*anywheresoftware.b4a.objects.B2AABB*/ ,_tasks);
 //BA.debugLineNum = 512;BA.debugLine="Return True";
if (true) return __c.True;
 //BA.debugLineNum = 513;BA.debugLine="End Sub";
return false;
}
public b4a.example.bitmapcreator  _getcurrentbc() throws Exception{
 //BA.debugLineNum = 491;BA.debugLine="Public Sub getCurrentBC As BitmapCreator";
 //BA.debugLineNum = 492;BA.debugLine="Return TargetViewBC(TargetViewBCIndex)";
if (true) return _targetviewbc[_targetviewbcindex];
 //BA.debugLineNum = 493;BA.debugLine="End Sub";
return null;
}
public Object  _getcustomproperty(b4a.example.x2tilemap._x2tileobjecttemplate _template,String _key) throws Exception{
Object _o = null;
String _s = "";
 //BA.debugLineNum = 421;BA.debugLine="Public Sub GetCustomProperty(Template As X2TileObj";
 //BA.debugLineNum = 422;BA.debugLine="Dim o As Object = Template.CustomProps.Get(Key)";
_o = _template.CustomProps /*anywheresoftware.b4a.objects.collections.Map*/ .Get((Object)(_key));
 //BA.debugLineNum = 423;BA.debugLine="If o = Null Then";
if (_o== null) { 
 //BA.debugLineNum = 424;BA.debugLine="o = DefaultCustomProperties.Get(Key)";
_o = _defaultcustomproperties.Get((Object)(_key));
 };
 //BA.debugLineNum = 426;BA.debugLine="If o = Null Then";
if (_o== null) { 
 //BA.debugLineNum = 427;BA.debugLine="Log($\"Error: cannot find property: ${Key}\"$)";
__c.LogImpl("957540614",("Error: cannot find property: "+__c.SmartStringFormatter("",(Object)(_key))+""),0);
 };
 //BA.debugLineNum = 429;BA.debugLine="If o Is String Then";
if (_o instanceof String) { 
 //BA.debugLineNum = 430;BA.debugLine="Dim s As String = o";
_s = BA.ObjectToString(_o);
 //BA.debugLineNum = 431;BA.debugLine="Return s.Trim";
if (true) return (Object)(_s.trim());
 };
 //BA.debugLineNum = 433;BA.debugLine="Return o";
if (true) return _o;
 //BA.debugLineNum = 434;BA.debugLine="End Sub";
return null;
}
public b4a.example.x2tilemap._x2tileobjecttemplate  _getobjecttemplate(String _layer,int _id) throws Exception{
b4a.example.x2tilemap._x2objectslayer _ol = null;
b4a.example.x2tilemap._x2tileobjecttemplate _template = null;
 //BA.debugLineNum = 307;BA.debugLine="Public Sub GetObjectTemplate (Layer As String, Id";
 //BA.debugLineNum = 308;BA.debugLine="Dim ol As X2ObjectsLayer = Layers.Get(Layer)";
_ol = (b4a.example.x2tilemap._x2objectslayer)(_layers.Get((Object)(_layer)));
 //BA.debugLineNum = 309;BA.debugLine="Dim template As X2TileObjectTemplate = ol.Objects";
_template = (b4a.example.x2tilemap._x2tileobjecttemplate)(_ol.ObjectsById /*anywheresoftware.b4a.objects.collections.Map*/ .Get((Object)(_id)));
 //BA.debugLineNum = 310;BA.debugLine="If template = Null Then";
if (_template== null) { 
 //BA.debugLineNum = 311;BA.debugLine="Log($\"ERROR: Template not found. Layer: ${Layer}";
__c.LogImpl("957147396",("ERROR: Template not found. Layer: "+__c.SmartStringFormatter("",(Object)(_layer))+", Id: "+__c.SmartStringFormatter("",(Object)(_id))+""),0);
 };
 //BA.debugLineNum = 313;BA.debugLine="Return template";
if (true) return _template;
 //BA.debugLineNum = 314;BA.debugLine="End Sub";
return null;
}
public b4a.example.x2tilemap._x2tileobjecttemplate  _getobjecttemplatebyname(String _layer,String _name) throws Exception{
b4a.example.x2tilemap._x2objectslayer _ol = null;
b4a.example.x2tilemap._x2tileobjecttemplate _template = null;
 //BA.debugLineNum = 317;BA.debugLine="Public Sub GetObjectTemplateByName (Layer As Strin";
 //BA.debugLineNum = 318;BA.debugLine="Dim ol As X2ObjectsLayer = Layers.Get(Layer)";
_ol = (b4a.example.x2tilemap._x2objectslayer)(_layers.Get((Object)(_layer)));
 //BA.debugLineNum = 319;BA.debugLine="Dim template As X2TileObjectTemplate = ol.Objects";
_template = (b4a.example.x2tilemap._x2tileobjecttemplate)(_ol.ObjectsByName /*anywheresoftware.b4a.objects.collections.Map*/ .Get((Object)(_name)));
 //BA.debugLineNum = 320;BA.debugLine="If template = Null Then";
if (_template== null) { 
 //BA.debugLineNum = 321;BA.debugLine="Log($\"ERROR: Template not found. Layer: ${Layer}";
__c.LogImpl("957212932",("ERROR: Template not found. Layer: "+__c.SmartStringFormatter("",(Object)(_layer))+", Name: "+__c.SmartStringFormatter("",(Object)(_name))+""),0);
 };
 //BA.debugLineNum = 323;BA.debugLine="Return template";
if (true) return _template;
 //BA.debugLineNum = 324;BA.debugLine="End Sub";
return null;
}
public b4a.example.x2tilemap._x2tile  _gettilefromtilelayer(int _mapx,int _mapy,b4a.example.x2tilemap._x2internaltilelayer _layer) throws Exception{
b4a.example.x2tilemap._x2tile _tile = null;
int _cleanidentifier = 0;
b4a.example.x2tilemap._x2internaltileset _ts = null;
int _index = 0;
int _row = 0;
int _col = 0;
int _x = 0;
int _y = 0;
boolean _h = false;
boolean _v = false;
boolean _d = false;
anywheresoftware.b4a.objects.B4XCanvas.B4XRect _src = null;
b4a.example.bitmapcreator._compressedbc _cbc = null;
 //BA.debugLineNum = 599;BA.debugLine="Public Sub GetTileFromTileLayer (MapX As Int, MapY";
 //BA.debugLineNum = 600;BA.debugLine="Dim tile As X2Tile = Layer.Tiles(MapY * TilesPerR";
_tile = _layer.Tiles /*b4a.example.x2tilemap._x2tile[]*/ [(int) (_mapy*_tilesperrow+_mapx)];
 //BA.debugLineNum = 601;BA.debugLine="If tile.TileIdentifier = 0 Then Return Null";
if (_tile.TileIdentifier /*int*/ ==0) { 
if (true) return (b4a.example.x2tilemap._x2tile)(__c.Null);};
 //BA.debugLineNum = 602;BA.debugLine="If tile.CBC <> Null Then Return tile";
if (_tile.CBC /*b4a.example.bitmapcreator._compressedbc*/ != null) { 
if (true) return _tile;};
 //BA.debugLineNum = 603;BA.debugLine="If TilesCBC.ContainsKey(tile.TileIdentifier) Then";
if (_tilescbc.ContainsKey((Object)(_tile.TileIdentifier /*int*/ ))) { 
 //BA.debugLineNum = 604;BA.debugLine="tile.CBC = TilesCBC.Get(tile.TileIdentifier)";
_tile.CBC /*b4a.example.bitmapcreator._compressedbc*/  = (b4a.example.bitmapcreator._compressedbc)(_tilescbc.Get((Object)(_tile.TileIdentifier /*int*/ )));
 //BA.debugLineNum = 605;BA.debugLine="Return tile";
if (true) return _tile;
 };
 //BA.debugLineNum = 607;BA.debugLine="Dim CleanIdentifier As Int = Bit.And(0x1FFFFFFF,";
_cleanidentifier = __c.Bit.And(((int)0x1fffffff),_tile.TileIdentifier /*int*/ );
 //BA.debugLineNum = 608;BA.debugLine="For Each ts As X2InternalTileSet In TileSets.Valu";
{
final anywheresoftware.b4a.BA.IterableList group9 = _tilesets.Values();
final int groupLen9 = group9.getSize()
;int index9 = 0;
;
for (; index9 < groupLen9;index9++){
_ts = (b4a.example.x2tilemap._x2internaltileset)(group9.Get(index9));
 //BA.debugLineNum = 609;BA.debugLine="If ts.FirstGID <= CleanIdentifier And ts.FirstGI";
if (_ts.FirstGID /*int*/ <=_cleanidentifier && _ts.FirstGID /*int*/ +_ts.Count /*int*/ >_cleanidentifier) { 
if (true) break;};
 }
};
 //BA.debugLineNum = 611;BA.debugLine="Dim index As Int = CleanIdentifier - ts.FirstGID";
_index = (int) (_cleanidentifier-_ts.FirstGID /*int*/ );
 //BA.debugLineNum = 612;BA.debugLine="Dim row As Int = index / ts.Columns";
_row = (int) (_index/(double)_ts.Columns /*int*/ );
 //BA.debugLineNum = 613;BA.debugLine="Dim col As Int = index Mod ts.Columns";
_col = (int) (_index%_ts.Columns /*int*/ );
 //BA.debugLineNum = 614;BA.debugLine="Dim x As Int = ts.Margin + col * (ts.TileWidth +";
_x = (int) (_ts.Margin /*int*/ +_col*(_ts.TileWidth /*int*/ +_ts.Spacing /*int*/ ));
 //BA.debugLineNum = 615;BA.debugLine="Dim y As Int = ts.Margin + row * (ts.TileHeight +";
_y = (int) (_ts.Margin /*int*/ +_row*(_ts.TileHeight /*int*/ +_ts.Spacing /*int*/ ));
 //BA.debugLineNum = 616;BA.debugLine="Dim h As Boolean = Bit.And(tile.TileIdentifier, F";
_h = __c.Bit.And(_tile.TileIdentifier /*int*/ ,_flipped_horizontally)!=0;
 //BA.debugLineNum = 617;BA.debugLine="Dim v As Boolean = Bit.And(tile.TileIdentifier, F";
_v = __c.Bit.And(_tile.TileIdentifier /*int*/ ,_flipped_vertically)!=0;
 //BA.debugLineNum = 618;BA.debugLine="Dim d As Boolean = Bit.And(tile.TileIdentifier, F";
_d = __c.Bit.And(_tile.TileIdentifier /*int*/ ,_flipped_diagonally_flag)!=0;
 //BA.debugLineNum = 620;BA.debugLine="Dim src As B4XRect";
_src = new anywheresoftware.b4a.objects.B4XCanvas.B4XRect();
 //BA.debugLineNum = 621;BA.debugLine="src.Initialize(x, y, x + ts.TileWidth, y + ts.Til";
_src.Initialize((float) (_x),(float) (_y),(float) (_x+_ts.TileWidth /*int*/ ),(float) (_y+_ts.TileHeight /*int*/ ));
 //BA.debugLineNum = 622;BA.debugLine="SingleTileBC.FillRect(xui.Color_Transparent, Sing";
_singletilebc._fillrect(_xui.Color_Transparent,_singletilebc._targetrect);
 //BA.debugLineNum = 623;BA.debugLine="X2.GraphicCache.DrawBitmapCreatorFlipped(SingleTi";
_x2._graphiccache /*b4a.example.x2spritegraphiccache*/ ._drawbitmapcreatorflipped /*String*/ (_singletilebc,_ts.TilesBC /*b4a.example.bitmapcreator*/ ,(float) (_singletilebc._mwidth/(double)_ts.TileWidth /*int*/ ),(float) (_singletilebc._mheight/(double)_ts.TileHeight /*int*/ ),_src,_h,_v,_d);
 //BA.debugLineNum = 624;BA.debugLine="Dim cbc As CompressedBC = SingleTileBC.ExtractCom";
_cbc = _singletilebc._extractcompressedbc(_singletilebc._targetrect,_x2._graphiccache /*b4a.example.x2spritegraphiccache*/ ._cbccache /*b4a.example.bitmapcreator._internalcompressedbccache*/ );
 //BA.debugLineNum = 625;BA.debugLine="TilesCBC.Put(tile.TileIdentifier, cbc)";
_tilescbc.Put((Object)(_tile.TileIdentifier /*int*/ ),(Object)(_cbc));
 //BA.debugLineNum = 626;BA.debugLine="tile.CBC = cbc";
_tile.CBC /*b4a.example.bitmapcreator._compressedbc*/  = _cbc;
 //BA.debugLineNum = 627;BA.debugLine="Return tile";
if (true) return _tile;
 //BA.debugLineNum = 628;BA.debugLine="End Sub";
return null;
}
public String  _initialize(anywheresoftware.b4a.BA _ba,b4a.example.x2utils _vx2,String _dir,String _filename,anywheresoftware.b4a.objects.B4XViewWrapper _targetview) throws Exception{
innerInitialize(_ba);
anywheresoftware.b4a.objects.collections.Map _all = null;
anywheresoftware.b4a.objects.collections.List _tilesetslist = null;
anywheresoftware.b4a.objects.collections.Map _ts = null;
int _fgid = 0;
anywheresoftware.b4a.objects.collections.List _layerslist = null;
anywheresoftware.b4a.objects.collections.Map _layer = null;
 //BA.debugLineNum = 47;BA.debugLine="Public Sub Initialize (vX2 As X2Utils, Dir As Stri";
 //BA.debugLineNum = 48;BA.debugLine="X2 = vX2";
_x2 = _vx2;
 //BA.debugLineNum = 49;BA.debugLine="TileSets.Initialize";
_tilesets.Initialize();
 //BA.debugLineNum = 50;BA.debugLine="Layers.Initialize";
_layers.Initialize();
 //BA.debugLineNum = 51;BA.debugLine="Dim all As Map = ReadJson(Dir, FileName)";
_all = new anywheresoftware.b4a.objects.collections.Map();
_all = _readjson(_dir,_filename);
 //BA.debugLineNum = 52;BA.debugLine="Dim TileSetsList As List = all.Get(\"tilesets\")";
_tilesetslist = new anywheresoftware.b4a.objects.collections.List();
_tilesetslist = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_all.Get((Object)("tilesets"))));
 //BA.debugLineNum = 53;BA.debugLine="For Each ts As Map In TileSetsList";
_ts = new anywheresoftware.b4a.objects.collections.Map();
{
final anywheresoftware.b4a.BA.IterableList group6 = _tilesetslist;
final int groupLen6 = group6.getSize()
;int index6 = 0;
;
for (; index6 < groupLen6;index6++){
_ts = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(group6.Get(index6)));
 //BA.debugLineNum = 54;BA.debugLine="Dim fgid As Int = ts.Get(\"firstgid\")";
_fgid = (int)(BA.ObjectToNumber(_ts.Get((Object)("firstgid"))));
 //BA.debugLineNum = 55;BA.debugLine="If ts.ContainsKey(\"source\") Then";
if (_ts.ContainsKey((Object)("source"))) { 
 //BA.debugLineNum = 56;BA.debugLine="ts = ReadJson(Dir, ts.Get(\"source\"))";
_ts = _readjson(_dir,BA.ObjectToString(_ts.Get((Object)("source"))));
 };
 //BA.debugLineNum = 58;BA.debugLine="LoadTileSet (ts, fgid, Dir)";
_loadtileset(_ts,_fgid,_dir);
 }
};
 //BA.debugLineNum = 61;BA.debugLine="TilesCBC.Initialize";
_tilescbc.Initialize();
 //BA.debugLineNum = 62;BA.debugLine="TilesPerRow = all.Get(\"width\")";
_tilesperrow = (int)(BA.ObjectToNumber(_all.Get((Object)("width"))));
 //BA.debugLineNum = 63;BA.debugLine="TilesPerColumn = all.Get(\"height\")";
_tilespercolumn = (int)(BA.ObjectToNumber(_all.Get((Object)("height"))));
 //BA.debugLineNum = 64;BA.debugLine="OriginalTileWidthPixels = all.Get(\"tilewidth\")";
_originaltilewidthpixels = (int)(BA.ObjectToNumber(_all.Get((Object)("tilewidth"))));
 //BA.debugLineNum = 65;BA.debugLine="OriginalTileHeightPixels = all.Get(\"tileheight\")";
_originaltileheightpixels = (int)(BA.ObjectToNumber(_all.Get((Object)("tileheight"))));
 //BA.debugLineNum = 66;BA.debugLine="TileMapVersion = all.GetDefault(\"version\", 1)";
_tilemapversion = (float)(BA.ObjectToNumber(_all.GetDefault((Object)("version"),(Object)(1))));
 //BA.debugLineNum = 67;BA.debugLine="MapBottomYOriginalPixels = OriginalTileHeightPixe";
_mapbottomyoriginalpixels = (int) (_originaltileheightpixels*_tilespercolumn);
 //BA.debugLineNum = 68;BA.debugLine="Dim LayersList As List = all.Get(\"layers\")";
_layerslist = new anywheresoftware.b4a.objects.collections.List();
_layerslist = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_all.Get((Object)("layers"))));
 //BA.debugLineNum = 69;BA.debugLine="For Each layer As Map In LayersList";
_layer = new anywheresoftware.b4a.objects.collections.Map();
{
final anywheresoftware.b4a.BA.IterableList group21 = _layerslist;
final int groupLen21 = group21.getSize()
;int index21 = 0;
;
for (; index21 < groupLen21;index21++){
_layer = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(group21.Get(index21)));
 //BA.debugLineNum = 70;BA.debugLine="If layer.ContainsKey(\"data\") Then";
if (_layer.ContainsKey((Object)("data"))) { 
 //BA.debugLineNum = 71;BA.debugLine="ParseTileLayer(layer)";
_parsetilelayer(_layer);
 }else if(_layer.ContainsKey((Object)("objects"))) { 
 //BA.debugLineNum = 73;BA.debugLine="ParseObjectsLayer(layer)";
_parseobjectslayer(_layer);
 };
 }
};
 //BA.debugLineNum = 76;BA.debugLine="ReadObjectsTemplate";
_readobjectstemplate();
 //BA.debugLineNum = 77;BA.debugLine="mTargetView = TargetView";
_mtargetview = _targetview;
 //BA.debugLineNum = 78;BA.debugLine="ReuseTilesRect.Initialize(-1, -1, -1, -1)";
_reusetilesrect.Initialize((float) (-1),(float) (-1),(float) (-1),(float) (-1));
 //BA.debugLineNum = 79;BA.debugLine="LastDrawnScreenCompleted.Set(-1, -1)";
_lastdrawnscreencompleted.Set((float) (-1),(float) (-1));
 //BA.debugLineNum = 80;BA.debugLine="LastDrawnScreenCenterStarted.Set(-1, -1)";
_lastdrawnscreencenterstarted.Set((float) (-1),(float) (-1));
 //BA.debugLineNum = 81;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.collections.List  _listofmapcoordinatestolistoflocalvecs(anywheresoftware.b4a.objects.collections.List _points,float _offsetxmeters,float _offsetymeters) throws Exception{
anywheresoftware.b4a.objects.collections.List _res = null;
anywheresoftware.b4a.objects.collections.Map _p = null;
float _x = 0f;
float _y = 0f;
 //BA.debugLineNum = 436;BA.debugLine="Private Sub ListOfMapCoordinatesToListOfLocalVecs";
 //BA.debugLineNum = 437;BA.debugLine="Dim res As List";
_res = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 438;BA.debugLine="res.Initialize";
_res.Initialize();
 //BA.debugLineNum = 439;BA.debugLine="For Each p As Map In points";
_p = new anywheresoftware.b4a.objects.collections.Map();
{
final anywheresoftware.b4a.BA.IterableList group3 = _points;
final int groupLen3 = group3.getSize()
;int index3 = 0;
;
for (; index3 < groupLen3;index3++){
_p = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(group3.Get(index3)));
 //BA.debugLineNum = 440;BA.debugLine="Dim x As Float = p.Get(\"x\")";
_x = (float)(BA.ObjectToNumber(_p.Get((Object)("x"))));
 //BA.debugLineNum = 441;BA.debugLine="Dim y As Float = p.Get(\"y\")";
_y = (float)(BA.ObjectToNumber(_p.Get((Object)("y"))));
 //BA.debugLineNum = 442;BA.debugLine="res.Add(X2.CreateVec2(x * MapXToMeter + OffsetXM";
_res.Add((Object)(_x2._createvec2 /*anywheresoftware.b4a.objects.B2Vec2*/ ((float) (_x*_mapxtometer+_offsetxmeters),(float) ((-_y)*_mapytometer+_offsetymeters))));
 }
};
 //BA.debugLineNum = 444;BA.debugLine="Return res";
if (true) return _res;
 //BA.debugLineNum = 445;BA.debugLine="End Sub";
return null;
}
public String  _loadgraphicforshape(anywheresoftware.b4a.objects.B2Shape.ConcreteB2Shape _shape,String _graphicfile,b4a.example.x2tilemap._x2tileobjecttemplate _template) throws Exception{
anywheresoftware.b4a.objects.B2Vec2 _shapesize = null;
anywheresoftware.b4a.objects.collections.List _files = null;
anywheresoftware.b4a.keywords.StringBuilderWrapper _name = null;
int _i = 0;
String _f = "";
boolean _nearestneighbor = false;
anywheresoftware.b4a.objects.collections.List _bmps = null;
String _rowsandcolumns = "";
int _angleinterval = 0;
String[] _xy = null;
anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp = null;
boolean _keepaspectratio = false;
b4a.example.bitmapcreator _original = null;
b4a.example.x2utils._x2scaledbitmap _sb = null;
b4a.example.x2spritegraphiccache._x2spritegraphicdata _data = null;
 //BA.debugLineNum = 363;BA.debugLine="Private Sub LoadGraphicForShape (Shape As B2Shape,";
 //BA.debugLineNum = 364;BA.debugLine="Dim ShapeSize As B2Vec2 = X2.GetShapeWidthAndHeig";
_shapesize = _x2._getshapewidthandheight /*anywheresoftware.b4a.objects.B2Vec2*/ (_shape);
 //BA.debugLineNum = 365;BA.debugLine="Dim files As List";
_files = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 366;BA.debugLine="files.Initialize";
_files.Initialize();
 //BA.debugLineNum = 367;BA.debugLine="files.Add(GraphicFile)";
_files.Add((Object)(_graphicfile));
 //BA.debugLineNum = 368;BA.debugLine="Dim name As StringBuilder";
_name = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 369;BA.debugLine="name.Initialize";
_name.Initialize();
 //BA.debugLineNum = 370;BA.debugLine="name.Append($\"${GraphicFile}_$1.2{ShapeSize.X}x$1";
_name.Append((""+__c.SmartStringFormatter("",(Object)(_graphicfile))+"_"+__c.SmartStringFormatter("1.2",(Object)(_shapesize.getX()))+"x"+__c.SmartStringFormatter("1.2",(Object)(_shapesize.getY()))+""));
 //BA.debugLineNum = 372;BA.debugLine="Dim i As Int = 2";
_i = (int) (2);
 //BA.debugLineNum = 373;BA.debugLine="Do While Template.CustomProps.ContainsKey(\"graphi";
while (_template.CustomProps /*anywheresoftware.b4a.objects.collections.Map*/ .ContainsKey((Object)("graphic file "+BA.NumberToString(_i)))) {
 //BA.debugLineNum = 374;BA.debugLine="Dim f As String = Template.CustomProps.Get(\"grap";
_f = BA.ObjectToString(_template.CustomProps /*anywheresoftware.b4a.objects.collections.Map*/ .Get((Object)("graphic file "+BA.NumberToString(_i))));
 //BA.debugLineNum = 375;BA.debugLine="files.Add(f)";
_files.Add((Object)(_f));
 //BA.debugLineNum = 376;BA.debugLine="name.Append(f)";
_name.Append(_f);
 //BA.debugLineNum = 377;BA.debugLine="i = i + 1";
_i = (int) (_i+1);
 }
;
 //BA.debugLineNum = 379;BA.debugLine="If X2.GraphicCache.GetGraphicsCount(name) = 0 The";
if (_x2._graphiccache /*b4a.example.x2spritegraphiccache*/ ._getgraphicscount /*int*/ (BA.ObjectToString(_name))==0) { 
 //BA.debugLineNum = 380;BA.debugLine="Dim NearestNeighbor As Boolean = GetCustomProper";
_nearestneighbor = BA.ObjectToBoolean(_getcustomproperty(_template,"nearest neighbor scaling"));
 //BA.debugLineNum = 381;BA.debugLine="Dim bmps As List";
_bmps = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 382;BA.debugLine="Dim RowsAndColumns As String = GetCustomProperty";
_rowsandcolumns = BA.ObjectToString(_getcustomproperty(_template,"graphic sheet: rows, columns"));
 //BA.debugLineNum = 383;BA.debugLine="Dim AngleInterval As Int = GetCustomProperty(Tem";
_angleinterval = (int)(BA.ObjectToNumber(_getcustomproperty(_template,"angle interval")));
 //BA.debugLineNum = 384;BA.debugLine="If RowsAndColumns <> \"1, 1\" Then";
if ((_rowsandcolumns).equals("1, 1") == false) { 
 //BA.debugLineNum = 385;BA.debugLine="Dim xy() As String = Regex.Split(\"[,\\s]+\", Rows";
_xy = __c.Regex.Split("[,\\s]+",_rowsandcolumns);
 //BA.debugLineNum = 386;BA.debugLine="If xy(0) <> \"1\" Or xy(1) <> \"1\" Then";
if ((_xy[(int) (0)]).equals("1") == false || (_xy[(int) (1)]).equals("1") == false) { 
 //BA.debugLineNum = 387;BA.debugLine="Dim bmp As B4XBitmap = xui.LoadBitmap(File.Dir";
_bmp = new anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper();
_bmp = _xui.LoadBitmap(__c.File.getDirAssets(),_graphicfile);
 //BA.debugLineNum = 388;BA.debugLine="If NearestNeighbor Then";
if (_nearestneighbor) { 
 //BA.debugLineNum = 389;BA.debugLine="bmps = X2.ReadSpritesBCs(X2.BitmapToBC(bmp, 1";
_bmps = _x2._readspritesbcs /*anywheresoftware.b4a.objects.collections.List*/ (_x2._bitmaptobc /*b4a.example.bitmapcreator*/ (_bmp,(float) (1)),(int)(Double.parseDouble(_xy[(int) (0)])),(int)(Double.parseDouble(_xy[(int) (1)])),_shapesize.getX(),_shapesize.getY());
 }else {
 //BA.debugLineNum = 391;BA.debugLine="bmps = X2.ReadSprites(bmp, xy(0), xy(1), Shap";
_bmps = _x2._readsprites /*anywheresoftware.b4a.objects.collections.List*/ (_bmp,(int)(Double.parseDouble(_xy[(int) (0)])),(int)(Double.parseDouble(_xy[(int) (1)])),_shapesize.getX(),_shapesize.getY());
 };
 };
 };
 //BA.debugLineNum = 395;BA.debugLine="If bmps.IsInitialized = False Then";
if (_bmps.IsInitialized()==__c.False) { 
 //BA.debugLineNum = 396;BA.debugLine="Dim KeepAspectRatio As Boolean = GetCustomPrope";
_keepaspectratio = BA.ObjectToBoolean(_getcustomproperty(_template,"graphic keep aspect ratio"));
 //BA.debugLineNum = 397;BA.debugLine="bmps.Initialize";
_bmps.Initialize();
 //BA.debugLineNum = 398;BA.debugLine="For Each f As String In files";
{
final anywheresoftware.b4a.BA.IterableList group34 = _files;
final int groupLen34 = group34.getSize()
;int index34 = 0;
;
for (; index34 < groupLen34;index34++){
_f = BA.ObjectToString(group34.Get(index34));
 //BA.debugLineNum = 399;BA.debugLine="If NearestNeighbor Then";
if (_nearestneighbor) { 
 //BA.debugLineNum = 400;BA.debugLine="Dim original As BitmapCreator = X2.BitmapToBC";
_original = _x2._bitmaptobc /*b4a.example.bitmapcreator*/ (_xui.LoadBitmap(__c.File.getDirAssets(),_f),(float) (1));
 //BA.debugLineNum = 401;BA.debugLine="bmps.Add(X2.NearestNeighborResize(original, o";
_bmps.Add((Object)(_x2._nearestneighborresize /*b4a.example.bitmapcreator*/ (_original,_original._targetrect,(float) (_x2._meterstobcpixels /*int*/ (_shapesize.getX())),(float) (_x2._meterstobcpixels /*int*/ (_shapesize.getY())),_keepaspectratio)));
 }else {
 //BA.debugLineNum = 403;BA.debugLine="Dim sb As X2ScaledBitmap = X2.LoadBmp(File.Di";
_sb = _x2._loadbmp /*b4a.example.x2utils._x2scaledbitmap*/ (__c.File.getDirAssets(),_f,_shapesize.getX(),_shapesize.getY(),_keepaspectratio);
 //BA.debugLineNum = 404;BA.debugLine="bmps.Add(sb)";
_bmps.Add((Object)(_sb));
 };
 }
};
 };
 //BA.debugLineNum = 408;BA.debugLine="If NearestNeighbor Then";
if (_nearestneighbor) { 
 //BA.debugLineNum = 409;BA.debugLine="Dim data As X2SpriteGraphicData = X2.GraphicCac";
_data = _x2._graphiccache /*b4a.example.x2spritegraphiccache*/ ._putgraphicbcs /*b4a.example.x2spritegraphiccache._x2spritegraphicdata*/ (BA.ObjectToString(_name),_bmps,BA.ObjectToBoolean(_getcustomproperty(_template,"antialias")),_angleinterval);
 }else {
 //BA.debugLineNum = 411;BA.debugLine="Dim data As X2SpriteGraphicData = X2.GraphicCac";
_data = _x2._graphiccache /*b4a.example.x2spritegraphiccache*/ ._putgraphic2 /*b4a.example.x2spritegraphiccache._x2spritegraphicdata*/ (BA.ObjectToString(_name),_bmps,BA.ObjectToBoolean(_getcustomproperty(_template,"antialias")),_angleinterval);
 };
 //BA.debugLineNum = 413;BA.debugLine="data.VerticalSymmetry = GetCustomProperty(Templa";
_data.VerticalSymmetry /*boolean*/  = BA.ObjectToBoolean(_getcustomproperty(_template,"vertical symmetry"));
 //BA.debugLineNum = 414;BA.debugLine="data.HorizontalSymmetry = GetCustomProperty(Temp";
_data.HorizontalSymmetry /*boolean*/  = BA.ObjectToBoolean(_getcustomproperty(_template,"horizontal symmetry"));
 };
 //BA.debugLineNum = 417;BA.debugLine="Return name";
if (true) return BA.ObjectToString(_name);
 //BA.debugLineNum = 418;BA.debugLine="End Sub";
return "";
}
public String  _loadtileset(anywheresoftware.b4a.objects.collections.Map _m,int _firstgid,String _dir) throws Exception{
b4a.example.x2tilemap._x2internaltileset _ts = null;
 //BA.debugLineNum = 457;BA.debugLine="Private Sub LoadTileSet (m As Map, FirstGID As Int";
 //BA.debugLineNum = 459;BA.debugLine="Dim ts As X2InternalTileSet";
_ts = new b4a.example.x2tilemap._x2internaltileset();
 //BA.debugLineNum = 460;BA.debugLine="ts.Initialize";
_ts.Initialize();
 //BA.debugLineNum = 461;BA.debugLine="ts.Columns = m.Get(\"columns\")";
_ts.Columns /*int*/  = (int)(BA.ObjectToNumber(_m.Get((Object)("columns"))));
 //BA.debugLineNum = 462;BA.debugLine="ts.Name = m.Get(\"name\")";
_ts.Name /*String*/  = BA.ObjectToString(_m.Get((Object)("name")));
 //BA.debugLineNum = 463;BA.debugLine="If ts.Columns = 0 Then";
if (_ts.Columns /*int*/ ==0) { 
 //BA.debugLineNum = 464;BA.debugLine="Log($\"Skipping tile set: ${ts.Name}\"$)";
__c.LogImpl("957802759",("Skipping tile set: "+__c.SmartStringFormatter("",(Object)(_ts.Name /*String*/ ))+""),0);
 //BA.debugLineNum = 465;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 467;BA.debugLine="ts.TilesBC = X2.BitmapToBC(xui.LoadBitmap(Dir, m.";
_ts.TilesBC /*b4a.example.bitmapcreator*/  = _x2._bitmaptobc /*b4a.example.bitmapcreator*/ (_xui.LoadBitmap(_dir,BA.ObjectToString(_m.Get((Object)("image")))),(float) (1));
 //BA.debugLineNum = 468;BA.debugLine="ts.FirstGID = FirstGID";
_ts.FirstGID /*int*/  = _firstgid;
 //BA.debugLineNum = 469;BA.debugLine="ts.Margin = m.Get(\"margin\")";
_ts.Margin /*int*/  = (int)(BA.ObjectToNumber(_m.Get((Object)("margin"))));
 //BA.debugLineNum = 470;BA.debugLine="ts.Spacing = m.Get(\"spacing\")";
_ts.Spacing /*int*/  = (int)(BA.ObjectToNumber(_m.Get((Object)("spacing"))));
 //BA.debugLineNum = 471;BA.debugLine="ts.Count = m.Get(\"tilecount\")";
_ts.Count /*int*/  = (int)(BA.ObjectToNumber(_m.Get((Object)("tilecount"))));
 //BA.debugLineNum = 472;BA.debugLine="ts.TileWidth = m.Get(\"tilewidth\")";
_ts.TileWidth /*int*/  = (int)(BA.ObjectToNumber(_m.Get((Object)("tilewidth"))));
 //BA.debugLineNum = 473;BA.debugLine="ts.TileHeight = m.Get(\"tileheight\")";
_ts.TileHeight /*int*/  = (int)(BA.ObjectToNumber(_m.Get((Object)("tileheight"))));
 //BA.debugLineNum = 474;BA.debugLine="If TileSets.ContainsKey(ts.Name) Then";
if (_tilesets.ContainsKey((Object)(_ts.Name /*String*/ ))) { 
 //BA.debugLineNum = 475;BA.debugLine="Log(\"WARNING: Duplicate tile sets with same name";
__c.LogImpl("957802770","WARNING: Duplicate tile sets with same name: "+_ts.Name /*String*/ ,0);
 //BA.debugLineNum = 476;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 478;BA.debugLine="TileSets.Put(ts.Name, ts)";
_tilesets.Put((Object)(_ts.Name /*String*/ ),(Object)(_ts));
 //BA.debugLineNum = 479;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.B2Vec2  _mapxytoworldvec(float _x,float _y) throws Exception{
 //BA.debugLineNum = 448;BA.debugLine="Private Sub MapXYToWorldVec(x As Float, y As Float";
 //BA.debugLineNum = 449;BA.debugLine="Return X2.CreateVec2(x * MapXToMeter, (MapBottomY";
if (true) return _x2._createvec2 /*anywheresoftware.b4a.objects.B2Vec2*/ ((float) (_x*_mapxtometer),(float) ((_mapbottomyoriginalpixels-_y)*_mapytometer));
 //BA.debugLineNum = 450;BA.debugLine="End Sub";
return null;
}
public String  _parseobjectslayer(anywheresoftware.b4a.objects.collections.Map _layer) throws Exception{
b4a.example.x2tilemap._x2objectslayer _ol = null;
anywheresoftware.b4a.objects.collections.List _objects = null;
int _i = 0;
anywheresoftware.b4a.objects.collections.Map _om = null;
b4a.example.x2tilemap._x2tileobjecttemplate _template = null;
 //BA.debugLineNum = 95;BA.debugLine="Private Sub ParseObjectsLayer (layer As Map)";
 //BA.debugLineNum = 96;BA.debugLine="Dim ol As X2ObjectsLayer";
_ol = new b4a.example.x2tilemap._x2objectslayer();
 //BA.debugLineNum = 97;BA.debugLine="ol.Initialize";
_ol.Initialize();
 //BA.debugLineNum = 98;BA.debugLine="ol.ObjectsById.Initialize";
_ol.ObjectsById /*anywheresoftware.b4a.objects.collections.Map*/ .Initialize();
 //BA.debugLineNum = 99;BA.debugLine="ol.ObjectsByName.Initialize";
_ol.ObjectsByName /*anywheresoftware.b4a.objects.collections.Map*/ .Initialize();
 //BA.debugLineNum = 100;BA.debugLine="ol.Name = layer.Get(\"name\")";
_ol.Name /*String*/  = BA.ObjectToString(_layer.Get((Object)("name")));
 //BA.debugLineNum = 101;BA.debugLine="Dim objects As List = layer.Get(\"objects\")";
_objects = new anywheresoftware.b4a.objects.collections.List();
_objects = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_layer.Get((Object)("objects"))));
 //BA.debugLineNum = 103;BA.debugLine="For i = 0 To objects.Size - 1";
{
final int step7 = 1;
final int limit7 = (int) (_objects.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit7 ;_i = _i + step7 ) {
 //BA.debugLineNum = 104;BA.debugLine="Dim om As Map = objects.Get(i)";
_om = new anywheresoftware.b4a.objects.collections.Map();
_om = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_objects.Get(_i)));
 //BA.debugLineNum = 105;BA.debugLine="If om.ContainsKey(\"gid\") Then";
if (_om.ContainsKey((Object)("gid"))) { 
 //BA.debugLineNum = 106;BA.debugLine="If om.Get(\"name\") <> \"\" Then";
if ((_om.Get((Object)("name"))).equals((Object)("")) == false) { 
 //BA.debugLineNum = 107;BA.debugLine="Log($\"Skipping tile object: (${om.Get(\"name\")}";
__c.LogImpl("956557580",("Skipping tile object: ("+__c.SmartStringFormatter("",_om.Get((Object)("name")))+")"),0);
 };
 //BA.debugLineNum = 109;BA.debugLine="Continue";
if (true) continue;
 };
 //BA.debugLineNum = 111;BA.debugLine="If om.Get(\"type\") <> \"x2\" Then";
if ((_om.Get((Object)("type"))).equals((Object)("x2")) == false) { 
 //BA.debugLineNum = 112;BA.debugLine="Log($\"Type should be set to x2 (${om.Get(\"name\"";
__c.LogImpl("956557585",("Type should be set to x2 ("+__c.SmartStringFormatter("",_om.Get((Object)("name")))+")"),0);
 //BA.debugLineNum = 113;BA.debugLine="Continue";
if (true) continue;
 };
 //BA.debugLineNum = 115;BA.debugLine="Dim template As X2TileObjectTemplate";
_template = new b4a.example.x2tilemap._x2tileobjecttemplate();
 //BA.debugLineNum = 116;BA.debugLine="template.Initialize";
_template.Initialize();
 //BA.debugLineNum = 117;BA.debugLine="template.ObjectLayer = ol";
_template.ObjectLayer /*b4a.example.x2tilemap._x2objectslayer*/  = _ol;
 //BA.debugLineNum = 118;BA.debugLine="template.Id = om.Get(\"id\")";
_template.Id /*int*/  = (int)(BA.ObjectToNumber(_om.Get((Object)("id"))));
 //BA.debugLineNum = 119;BA.debugLine="template.Name = om.Get(\"name\")";
_template.Name /*String*/  = BA.ObjectToString(_om.Get((Object)("name")));
 //BA.debugLineNum = 120;BA.debugLine="template.Props = om";
_template.Props /*anywheresoftware.b4a.objects.collections.Map*/  = _om;
 //BA.debugLineNum = 121;BA.debugLine="If om.ContainsKey(\"properties\") = False Then";
if (_om.ContainsKey((Object)("properties"))==__c.False) { 
 //BA.debugLineNum = 122;BA.debugLine="template.CustomProps.Initialize";
_template.CustomProps /*anywheresoftware.b4a.objects.collections.Map*/ .Initialize();
 }else {
 //BA.debugLineNum = 124;BA.debugLine="If TileMapVersion >= 1.2 Then";
if (_tilemapversion>=1.2) { 
 //BA.debugLineNum = 125;BA.debugLine="template.CustomProps = ReadCustomProps(om.Get(";
_template.CustomProps /*anywheresoftware.b4a.objects.collections.Map*/  = _readcustomprops((anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_om.Get((Object)("properties")))));
 }else {
 //BA.debugLineNum = 127;BA.debugLine="template.CustomProps = ConvertMapToWritableMap";
_template.CustomProps /*anywheresoftware.b4a.objects.collections.Map*/  = _convertmaptowritablemapifneeded((anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_om.Get((Object)("properties")))));
 };
 };
 //BA.debugLineNum = 130;BA.debugLine="template.FirstTime = True";
_template.FirstTime /*boolean*/  = __c.True;
 //BA.debugLineNum = 132;BA.debugLine="ol.ObjectsById.Put(template.Id, template)";
_ol.ObjectsById /*anywheresoftware.b4a.objects.collections.Map*/ .Put((Object)(_template.Id /*int*/ ),(Object)(_template));
 //BA.debugLineNum = 133;BA.debugLine="ol.ObjectsByName.Put(template.Name, template)";
_ol.ObjectsByName /*anywheresoftware.b4a.objects.collections.Map*/ .Put((Object)(_template.Name /*String*/ ),(Object)(_template));
 }
};
 //BA.debugLineNum = 135;BA.debugLine="Layers.Put(ol.Name, ol)";
_layers.Put((Object)(_ol.Name /*String*/ ),(Object)(_ol));
 //BA.debugLineNum = 136;BA.debugLine="End Sub";
return "";
}
public String  _parsetilelayer(anywheresoftware.b4a.objects.collections.Map _layer) throws Exception{
String _compression = "";
byte[] _bytes = null;
b4a.example.x2tilemap._x2tile[] _tiles = null;
int _y = 0;
int _x = 0;
b4a.example.x2tilemap._x2internaltilelayer _l = null;
 //BA.debugLineNum = 242;BA.debugLine="Private Sub ParseTileLayer (layer As Map)";
 //BA.debugLineNum = 243;BA.debugLine="If layer.GetDefault(\"encoding\", \"\") <> \"base64\" T";
if ((_layer.GetDefault((Object)("encoding"),(Object)(""))).equals((Object)("base64")) == false) { 
 //BA.debugLineNum = 244;BA.debugLine="Log(\"ERROR: Invalid encoding!!!\")";
__c.LogImpl("956885250","ERROR: Invalid encoding!!!",0);
 //BA.debugLineNum = 245;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 247;BA.debugLine="Dim compression As String = layer.GetDefault(\"com";
_compression = BA.ObjectToString(_layer.GetDefault((Object)("compression"),(Object)("")));
 //BA.debugLineNum = 248;BA.debugLine="If compression <> \"gzip\" And compression <> \"zlib";
if ((_compression).equals("gzip") == false && (_compression).equals("zlib") == false) { 
 //BA.debugLineNum = 249;BA.debugLine="Log(\"ERROR: Invalid compression!!!\")";
__c.LogImpl("956885255","ERROR: Invalid compression!!!",0);
 //BA.debugLineNum = 250;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 252;BA.debugLine="Dim bytes() As Byte = su.DecodeBase64(layer.Get(\"";
_bytes = _su.DecodeBase64(BA.ObjectToString(_layer.Get((Object)("data"))));
 //BA.debugLineNum = 253;BA.debugLine="bytes = cs.DecompressBytes(bytes, compression)";
_bytes = _cs.DecompressBytes(_bytes,_compression);
 //BA.debugLineNum = 254;BA.debugLine="raf.Initialize3(bytes, True)";
_raf.Initialize3(_bytes,__c.True);
 //BA.debugLineNum = 255;BA.debugLine="Dim tiles(TilesPerRow * TilesPerColumn) As X2Tile";
_tiles = new b4a.example.x2tilemap._x2tile[(int) (_tilesperrow*_tilespercolumn)];
{
int d0 = _tiles.length;
for (int i0 = 0;i0 < d0;i0++) {
_tiles[i0] = new b4a.example.x2tilemap._x2tile();
}
}
;
 //BA.debugLineNum = 256;BA.debugLine="For y = 0 To TilesPerColumn - 1";
{
final int step14 = 1;
final int limit14 = (int) (_tilespercolumn-1);
_y = (int) (0) ;
for (;_y <= limit14 ;_y = _y + step14 ) {
 //BA.debugLineNum = 257;BA.debugLine="For x = 0 To TilesPerRow - 1";
{
final int step15 = 1;
final int limit15 = (int) (_tilesperrow-1);
_x = (int) (0) ;
for (;_x <= limit15 ;_x = _x + step15 ) {
 //BA.debugLineNum = 258;BA.debugLine="tiles(y * TilesPerRow + x).TileIdentifier = raf";
_tiles[(int) (_y*_tilesperrow+_x)].TileIdentifier /*int*/  = _raf.ReadInt(_raf.CurrentPosition);
 }
};
 }
};
 //BA.debugLineNum = 261;BA.debugLine="Dim l As X2InternalTileLayer";
_l = new b4a.example.x2tilemap._x2internaltilelayer();
 //BA.debugLineNum = 262;BA.debugLine="l.Initialize";
_l.Initialize();
 //BA.debugLineNum = 263;BA.debugLine="l.Name = layer.Get(\"name\")";
_l.Name /*String*/  = BA.ObjectToString(_layer.Get((Object)("name")));
 //BA.debugLineNum = 264;BA.debugLine="l.Tiles = tiles";
_l.Tiles /*b4a.example.x2tilemap._x2tile[]*/  = _tiles;
 //BA.debugLineNum = 265;BA.debugLine="Layers.Put(l.Name, l)";
_layers.Put((Object)(_l.Name /*String*/ ),(Object)(_l));
 //BA.debugLineNum = 266;BA.debugLine="End Sub";
return "";
}
public String  _prepareobjectsdef(String _layer) throws Exception{
b4a.example.x2tilemap._x2objectslayer _ol = null;
b4a.example.x2tilemap._x2tileobjecttemplate _template = null;
 //BA.debugLineNum = 162;BA.debugLine="Public Sub PrepareObjectsDef (Layer As String)";
 //BA.debugLineNum = 163;BA.debugLine="Dim ol As X2ObjectsLayer = Layers.Get(Layer)";
_ol = (b4a.example.x2tilemap._x2objectslayer)(_layers.Get((Object)(_layer)));
 //BA.debugLineNum = 164;BA.debugLine="For Each template As X2TileObjectTemplate In ol.O";
{
final anywheresoftware.b4a.BA.IterableList group2 = _ol.ObjectsById /*anywheresoftware.b4a.objects.collections.Map*/ .Values();
final int groupLen2 = group2.getSize()
;int index2 = 0;
;
for (; index2 < groupLen2;index2++){
_template = (b4a.example.x2tilemap._x2tileobjecttemplate)(group2.Get(index2));
 //BA.debugLineNum = 165;BA.debugLine="template.Position = MapXYToWorldVec(template.Pro";
_template.Position /*anywheresoftware.b4a.objects.B2Vec2*/  = _mapxytoworldvec((float)(BA.ObjectToNumber(_template.Props /*anywheresoftware.b4a.objects.collections.Map*/ .Get((Object)("x")))),(float)(BA.ObjectToNumber(_template.Props /*anywheresoftware.b4a.objects.collections.Map*/ .Get((Object)("y")))));
 //BA.debugLineNum = 166;BA.debugLine="template.Tag = template.CustomProps.GetDefault(\"";
_template.Tag /*String*/  = BA.ObjectToString(_template.CustomProps /*anywheresoftware.b4a.objects.collections.Map*/ .GetDefault((Object)("tag"),(Object)("")));
 //BA.debugLineNum = 167;BA.debugLine="If GetCustomProperty(template, \"copy from id\") =";
if ((_getcustomproperty(_template,"copy from id")).equals((Object)(0))) { 
 //BA.debugLineNum = 168;BA.debugLine="CreateBodyDefAndFixtureDef(template)";
_createbodydefandfixturedef(_template);
 };
 }
};
 //BA.debugLineNum = 171;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.collections.Map  _readcustomprops(anywheresoftware.b4a.objects.collections.List _list) throws Exception{
anywheresoftware.b4a.objects.collections.Map _res = null;
anywheresoftware.b4a.objects.collections.Map _p = null;
 //BA.debugLineNum = 138;BA.debugLine="Private Sub ReadCustomProps (list As List) As Map";
 //BA.debugLineNum = 139;BA.debugLine="Dim res As Map";
_res = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 140;BA.debugLine="res.Initialize";
_res.Initialize();
 //BA.debugLineNum = 141;BA.debugLine="For Each p As Map In list";
_p = new anywheresoftware.b4a.objects.collections.Map();
{
final anywheresoftware.b4a.BA.IterableList group3 = _list;
final int groupLen3 = group3.getSize()
;int index3 = 0;
;
for (; index3 < groupLen3;index3++){
_p = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(group3.Get(index3)));
 //BA.debugLineNum = 142;BA.debugLine="res.Put(p.Get(\"name\"), p.Get(\"value\"))";
_res.Put(_p.Get((Object)("name")),_p.Get((Object)("value")));
 }
};
 //BA.debugLineNum = 144;BA.debugLine="Return res";
if (true) return _res;
 //BA.debugLineNum = 145;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.collections.Map  _readjson(String _dir,String _filename) throws Exception{
 //BA.debugLineNum = 452;BA.debugLine="Private Sub ReadJson (Dir As String, FileName As S";
 //BA.debugLineNum = 453;BA.debugLine="parser.Initialize(File.ReadString(Dir, FileName))";
_parser.Initialize(__c.File.ReadString(_dir,_filename));
 //BA.debugLineNum = 454;BA.debugLine="Return parser.NextObject";
if (true) return _parser.NextObject();
 //BA.debugLineNum = 455;BA.debugLine="End Sub";
return null;
}
public String  _readobjectstemplate() throws Exception{
anywheresoftware.b4a.objects.collections.List _l1 = null;
anywheresoftware.b4a.objects.collections.Map _m = null;
anywheresoftware.b4a.objects.collections.List _props = null;
anywheresoftware.b4a.objects.collections.Map _p = null;
 //BA.debugLineNum = 83;BA.debugLine="Private Sub ReadObjectsTemplate";
 //BA.debugLineNum = 84;BA.debugLine="DefaultCustomProperties.Initialize";
_defaultcustomproperties.Initialize();
 //BA.debugLineNum = 85;BA.debugLine="parser.Initialize(File.ReadString(File.DirAssets,";
_parser.Initialize(__c.File.ReadString(__c.File.getDirAssets(),"objecttypes.json"));
 //BA.debugLineNum = 86;BA.debugLine="Dim l1 As List = parser.NextArray";
_l1 = new anywheresoftware.b4a.objects.collections.List();
_l1 = _parser.NextArray();
 //BA.debugLineNum = 87;BA.debugLine="Dim m As Map = l1.Get(0)";
_m = new anywheresoftware.b4a.objects.collections.Map();
_m = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_l1.Get((int) (0))));
 //BA.debugLineNum = 88;BA.debugLine="Dim props As List = m.Get(\"properties\")";
_props = new anywheresoftware.b4a.objects.collections.List();
_props = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_m.Get((Object)("properties"))));
 //BA.debugLineNum = 89;BA.debugLine="For Each p As Map In props";
_p = new anywheresoftware.b4a.objects.collections.Map();
{
final anywheresoftware.b4a.BA.IterableList group6 = _props;
final int groupLen6 = group6.getSize()
;int index6 = 0;
;
for (; index6 < groupLen6;index6++){
_p = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(group6.Get(index6)));
 //BA.debugLineNum = 90;BA.debugLine="DefaultCustomProperties.Put(p.Get(\"name\"), p.Get";
_defaultcustomproperties.Put(_p.Get((Object)("name")),_p.Get((Object)("value")));
 }
};
 //BA.debugLineNum = 92;BA.debugLine="Log($\"Loading objecttypes.json v${DefaultCustomPr";
__c.LogImpl("956492041",("Loading objecttypes.json v"+__c.SmartStringFormatter("",_defaultcustomproperties.Get((Object)("x2 tiled version")))+""),0);
 //BA.debugLineNum = 93;BA.debugLine="End Sub";
return "";
}
public String  _setbackgroundbitmap(anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper _bmp) throws Exception{
 //BA.debugLineNum = 485;BA.debugLine="Public Sub SetBackgroundBitmap (bmp As B4XBitmap)";
 //BA.debugLineNum = 486;BA.debugLine="BackgroundColorBC.CopyPixelsFromBitmap(bmp)";
_backgroundcolorbc._copypixelsfrombitmap(_bmp);
 //BA.debugLineNum = 487;BA.debugLine="End Sub";
return "";
}
public String  _setbackgroundcolor(int _clr) throws Exception{
 //BA.debugLineNum = 481;BA.debugLine="Public Sub SetBackgroundColor (clr As Int)";
 //BA.debugLineNum = 482;BA.debugLine="BackgroundColorBC.FillRect(clr, BackgroundColorBC";
_backgroundcolorbc._fillrect(_clr,_backgroundcolorbc._targetrect);
 //BA.debugLineNum = 483;BA.debugLine="End Sub";
return "";
}
public String  _setdimensionsshared() throws Exception{
 //BA.debugLineNum = 299;BA.debugLine="Private Sub SetDimensionsShared";
 //BA.debugLineNum = 300;BA.debugLine="MapXToMeter = TileWidthMeters / OriginalTileWidth";
_mapxtometer = (float) (_tilewidthmeters/(double)_originaltilewidthpixels);
 //BA.debugLineNum = 301;BA.debugLine="MapYToMeter = TileHeightMeters / OriginalTileHeig";
_mapytometer = (float) (_tileheightmeters/(double)_originaltileheightpixels);
 //BA.debugLineNum = 302;BA.debugLine="MapAABB.Initialize2(X2.CreateVec2(0, 0), X2.Creat";
_mapaabb.Initialize2(_x2._createvec2 /*anywheresoftware.b4a.objects.B2Vec2*/ ((float) (0),(float) (0)),_x2._createvec2 /*anywheresoftware.b4a.objects.B2Vec2*/ ((float) (_tilewidthmeters*_tilesperrow),(float) (_tileheightmeters*_tilespercolumn)));
 //BA.debugLineNum = 303;BA.debugLine="Log($\"TileMap: AABB: ${MapAABB}, Map Pixels (X) p";
__c.LogImpl("957081860",("TileMap: AABB: "+__c.SmartStringFormatter("",(Object)(_mapaabb))+", Map Pixels (X) per Meter: "+__c.SmartStringFormatter("1.2",(Object)(1/(double)_mapxtometer))+", Map Pixels (Y) per Meter: "+__c.SmartStringFormatter("1.2",(Object)(1/(double)_mapytometer))+""),0);
 //BA.debugLineNum = 304;BA.debugLine="End Sub";
return "";
}
public String  _setsingletiledimensionsinbcpixels(int _widthpixels,int _heightpixels) throws Exception{
 //BA.debugLineNum = 283;BA.debugLine="Public Sub SetSingleTileDimensionsInBCPixels (Widt";
 //BA.debugLineNum = 284;BA.debugLine="TileWidthPixels = WidthPixels";
_tilewidthpixels = _widthpixels;
 //BA.debugLineNum = 285;BA.debugLine="TileHeightPixels = HeightPixels";
_tileheightpixels = _heightpixels;
 //BA.debugLineNum = 286;BA.debugLine="TileWidthMeters = TileWidthPixels / X2.mBCPixelsP";
_tilewidthmeters = (float) (_tilewidthpixels/(double)_x2._mbcpixelspermeter /*float*/ );
 //BA.debugLineNum = 287;BA.debugLine="TileHeightMeters = TileHeightPixels / X2.mBCPixel";
_tileheightmeters = (float) (_tileheightpixels/(double)_x2._mbcpixelspermeter /*float*/ );
 //BA.debugLineNum = 288;BA.debugLine="SingleTileBC.Initialize(TileWidthPixels, TileHeig";
_singletilebc._initialize(ba,_tilewidthpixels,_tileheightpixels);
 //BA.debugLineNum = 289;BA.debugLine="MetersToPixelsX = TileWidthPixels / TileWidthMete";
_meterstopixelsx = (float) (_tilewidthpixels/(double)_tilewidthmeters);
 //BA.debugLineNum = 290;BA.debugLine="MetersToPixelsY = TileHeightPixels / TileHeightMe";
_meterstopixelsy = (float) (_tileheightpixels/(double)_tileheightmeters);
 //BA.debugLineNum = 291;BA.debugLine="MapRectPixels.Initialize(0, 0, TileWidthPixels *";
_maprectpixels.Initialize((float) (0),(float) (0),(float) (_tilewidthpixels*_tilesperrow),(float) (_tileheightpixels*_tilespercolumn));
 //BA.debugLineNum = 292;BA.debugLine="SetDimensionsShared";
_setdimensionsshared();
 //BA.debugLineNum = 293;BA.debugLine="If mTargetView <> Null And mTargetView.IsInitiali";
if (_mtargetview!= null && _mtargetview.IsInitialized()) { 
 //BA.debugLineNum = 294;BA.debugLine="BackgroundColorBC.Initialize(X2.MainBC.mWidth, X";
_backgroundcolorbc._initialize(ba,_x2._mainbc /*b4a.example.bitmapcreator*/ ._mwidth,_x2._mainbc /*b4a.example.bitmapcreator*/ ._mheight);
 //BA.debugLineNum = 295;BA.debugLine="SetBackgroundColor(xui.Color_Transparent)";
_setbackgroundcolor(_xui.Color_Transparent);
 };
 //BA.debugLineNum = 297;BA.debugLine="End Sub";
return "";
}
public String  _setsingletiledimensionsinmeters(float _widthmeters,float _heightmeters) throws Exception{
 //BA.debugLineNum = 270;BA.debugLine="Public Sub SetSingleTileDimensionsInMeters (WidthM";
 //BA.debugLineNum = 271;BA.debugLine="If mTargetView <> Null And mTargetView.IsInitiali";
if (_mtargetview!= null && _mtargetview.IsInitialized()) { 
 //BA.debugLineNum = 272;BA.debugLine="TileWidthPixels = Round(WidthMeters * X2.mBCPixe";
_tilewidthpixels = (int) (__c.Round(_widthmeters*_x2._mbcpixelspermeter /*float*/ ));
 //BA.debugLineNum = 273;BA.debugLine="TileHeightPixels = Round(HeightMeters * X2.mBCPi";
_tileheightpixels = (int) (__c.Round(_heightmeters*_x2._mbcpixelspermeter /*float*/ ));
 //BA.debugLineNum = 274;BA.debugLine="SetSingleTileDimensionsInBCPixels(TileWidthPixel";
_setsingletiledimensionsinbcpixels(_tilewidthpixels,_tileheightpixels);
 }else {
 //BA.debugLineNum = 276;BA.debugLine="TileWidthMeters = WidthMeters";
_tilewidthmeters = _widthmeters;
 //BA.debugLineNum = 277;BA.debugLine="TileHeightMeters = HeightMeters";
_tileheightmeters = _heightmeters;
 //BA.debugLineNum = 278;BA.debugLine="SetDimensionsShared";
_setdimensionsshared();
 };
 //BA.debugLineNum = 280;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
