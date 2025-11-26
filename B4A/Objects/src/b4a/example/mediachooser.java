package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class mediachooser extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "b4a.example.mediachooser");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", b4a.example.mediachooser.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public Object _ion = null;
public anywheresoftware.b4a.audio.AudioRecordApp.VideoRecordApp _videorecorder = null;
public b4a.example.fileprovider _fileprovider1 = null;
public int _tempfileindex = 0;
public b4a.example.mediachooser._mediachooserresult _no_result = null;
public String _tempfolder = "";
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public Object _mcallback = null;
public String _meventname = "";
public int _progress_indeterminate = 0;
public int _progress_show = 0;
public int _progress_hide = 0;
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
public static class _mediachooserresult{
public boolean IsInitialized;
public boolean Success;
public String MediaDir;
public String MediaFile;
public String Mime;
public void Initialize() {
IsInitialized = true;
Success = false;
MediaDir = "";
MediaFile = "";
Mime = "";
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _captureimage() throws Exception{
ResumableSub_CaptureImage rsub = new ResumableSub_CaptureImage(this);
rsub.resume(ba, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_CaptureImage extends BA.ResumableSub {
public ResumableSub_CaptureImage(b4a.example.mediachooser parent) {
this.parent = parent;
}
b4a.example.mediachooser parent;
anywheresoftware.b4a.objects.IntentWrapper _i = null;
String _tempimagefile = "";
Object _u = null;
boolean _unused = false;
String _methodname = "";
Object[] _args = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
try {

        switch (state) {
            case -1:
{
parent.__c.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = 1;
 //BA.debugLineNum = 92;BA.debugLine="Dim i As Intent";
_i = new anywheresoftware.b4a.objects.IntentWrapper();
 //BA.debugLineNum = 93;BA.debugLine="i.Initialize(\"android.media.action.IMAGE_CAPTURE\"";
_i.Initialize("android.media.action.IMAGE_CAPTURE","");
 //BA.debugLineNum = 94;BA.debugLine="Dim tempImageFile As String = GetTempFile";
_tempimagefile = parent._gettempfile();
 //BA.debugLineNum = 95;BA.debugLine="Dim u As Object = FileProvider1.GetFileUri(tempIm";
_u = parent._fileprovider1._getfileuri /*Object*/ (_tempimagefile);
 //BA.debugLineNum = 96;BA.debugLine="i.PutExtra(\"output\", u) 'the image will be saved";
_i.PutExtra("output",_u);
 //BA.debugLineNum = 97;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 20;
this.catchState = 19;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 4;
this.catchState = 19;
 //BA.debugLineNum = 98;BA.debugLine="Wait For (StartForegroundService) Complete (unus";
parent.__c.WaitFor("complete", ba, this, parent._startforegroundservice());
this.state = 21;
return;
case 21:
//C
this.state = 4;
_unused = (Boolean) result[0];
;
 //BA.debugLineNum = 99;BA.debugLine="StartActivityForResult(i)";
parent._startactivityforresult(_i);
 //BA.debugLineNum = 100;BA.debugLine="Wait For ion_Event (MethodName As String, Args()";
parent.__c.WaitFor("ion_event", ba, this, null);
this.state = 22;
return;
case 22:
//C
this.state = 4;
_methodname = (String) result[0];
_args = (Object[]) result[1];
;
 //BA.debugLineNum = 101;BA.debugLine="StopForegroundService";
parent._stopforegroundservice();
 //BA.debugLineNum = 102;BA.debugLine="If -1 = Args(0) Then";
if (true) break;

case 4:
//if
this.state = 17;
if (-1==(double)(BA.ObjectToNumber(_args[(int) (0)]))) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 103;BA.debugLine="Try";
if (true) break;

case 7:
//try
this.state = 16;
this.catchState = 15;
this.state = 9;
if (true) break;

case 9:
//C
this.state = 10;
this.catchState = 15;
 //BA.debugLineNum = 104;BA.debugLine="If File.Exists(TempFolder, tempImageFile) Then";
if (true) break;

case 10:
//if
this.state = 13;
if (parent.__c.File.Exists(parent._tempfolder,_tempimagefile)) { 
this.state = 12;
}if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 105;BA.debugLine="Return CreateMediaChooserResult(True, TempFol";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent._createmediachooserresult(parent.__c.True,parent._tempfolder,_tempimagefile,parent._detectimagemime(parent._tempfolder,_tempimagefile))));return;};
 if (true) break;

case 13:
//C
this.state = 16;
;
 if (true) break;

case 15:
//C
this.state = 16;
this.catchState = 19;
 //BA.debugLineNum = 108;BA.debugLine="Log(LastException)";
parent.__c.LogImpl("941091089",BA.ObjectToString(parent.__c.LastException(parent.getActivityBA())),0);
 if (true) break;
if (true) break;

case 16:
//C
this.state = 17;
this.catchState = 19;
;
 if (true) break;

case 17:
//C
this.state = 20;
;
 if (true) break;

case 19:
//C
this.state = 20;
this.catchState = 0;
 //BA.debugLineNum = 112;BA.debugLine="Log(LastException)";
parent.__c.LogImpl("941091093",BA.ObjectToString(parent.__c.LastException(parent.getActivityBA())),0);
 if (true) break;
if (true) break;

case 20:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 114;BA.debugLine="Return NO_RESULT";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent._no_result));return;};
 //BA.debugLineNum = 115;BA.debugLine="End Sub";
if (true) break;
}} 
       catch (Exception e0) {
			
if (catchState == 0)
    throw e0;
else {
    state = catchState;
ba.setLastException(e0);}
            }
        }
    }
}
public void  _complete(boolean _unused) throws Exception{
}
public void  _ion_event(String _methodname,Object[] _args) throws Exception{
}
public anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _capturevideo() throws Exception{
ResumableSub_CaptureVideo rsub = new ResumableSub_CaptureVideo(this);
rsub.resume(ba, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_CaptureVideo extends BA.ResumableSub {
public ResumableSub_CaptureVideo(b4a.example.mediachooser parent) {
this.parent = parent;
}
b4a.example.mediachooser parent;
String _folder = "";
String _filename = "";
boolean _unused = false;
boolean _success = false;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
{
parent.__c.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = 1;
 //BA.debugLineNum = 77;BA.debugLine="Dim folder As String = FileProvider1.SharedFolder";
_folder = parent._fileprovider1._sharedfolder /*String*/ ;
 //BA.debugLineNum = 78;BA.debugLine="Dim FileName As String = GetTempFile";
_filename = parent._gettempfile();
 //BA.debugLineNum = 79;BA.debugLine="Wait For (StartForegroundService) Complete (unuse";
parent.__c.WaitFor("complete", ba, this, parent._startforegroundservice());
this.state = 7;
return;
case 7:
//C
this.state = 1;
_unused = (Boolean) result[0];
;
 //BA.debugLineNum = 80;BA.debugLine="VideoRecorder.Record3(folder, FileName, -1, FileP";
parent._videorecorder.Record3(ba,_folder,_filename,(int) (-1),(android.net.Uri)(parent._fileprovider1._getfileuri /*Object*/ (_filename)));
 //BA.debugLineNum = 81;BA.debugLine="Wait For VideoRecorder_RecordComplete (Success As";
parent.__c.WaitFor("videorecorder_recordcomplete", ba, this, null);
this.state = 8;
return;
case 8:
//C
this.state = 1;
_success = (Boolean) result[0];
;
 //BA.debugLineNum = 82;BA.debugLine="StopForegroundService";
parent._stopforegroundservice();
 //BA.debugLineNum = 83;BA.debugLine="If Success Then";
if (true) break;

case 1:
//if
this.state = 6;
if (_success) { 
this.state = 3;
}else {
this.state = 5;
}if (true) break;

case 3:
//C
this.state = 6;
 //BA.debugLineNum = 84;BA.debugLine="Return CreateMediaChooserResult(True, folder, Fi";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent._createmediachooserresult(parent.__c.True,_folder,_filename,"video/*")));return;};
 if (true) break;

case 5:
//C
this.state = 6;
 //BA.debugLineNum = 86;BA.debugLine="Return NO_RESULT";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent._no_result));return;};
 if (true) break;

case 6:
//C
this.state = -1;
;
 //BA.debugLineNum = 88;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _videorecorder_recordcomplete(boolean _success) throws Exception{
}
public anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _chooseimage(anywheresoftware.b4a.objects.B4XViewWrapper _b4ibutton) throws Exception{
ResumableSub_ChooseImage rsub = new ResumableSub_ChooseImage(this,_b4ibutton);
rsub.resume(ba, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_ChooseImage extends BA.ResumableSub {
public ResumableSub_ChooseImage(b4a.example.mediachooser parent,anywheresoftware.b4a.objects.B4XViewWrapper _b4ibutton) {
this.parent = parent;
this._b4ibutton = _b4ibutton;
}
b4a.example.mediachooser parent;
anywheresoftware.b4a.objects.B4XViewWrapper _b4ibutton;
b4a.example.mediachooser._mediachooserresult _result = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
{
parent.__c.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = -1;
 //BA.debugLineNum = 256;BA.debugLine="Wait For (ChooseMediaFromGallery(B4iButton, False";
parent.__c.WaitFor("complete", ba, this, parent._choosemediafromgallery(_b4ibutton,parent.__c.False));
this.state = 1;
return;
case 1:
//C
this.state = -1;
_result = (b4a.example.mediachooser._mediachooserresult) result[0];
;
 //BA.debugLineNum = 257;BA.debugLine="Return Result";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(_result));return;};
 //BA.debugLineNum = 258;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _choosemediafromgallery(anywheresoftware.b4a.objects.B4XViewWrapper _b4ibutton,boolean _video) throws Exception{
ResumableSub_ChooseMediaFromGallery rsub = new ResumableSub_ChooseMediaFromGallery(this,_b4ibutton,_video);
rsub.resume(ba, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_ChooseMediaFromGallery extends BA.ResumableSub {
public ResumableSub_ChooseMediaFromGallery(b4a.example.mediachooser parent,anywheresoftware.b4a.objects.B4XViewWrapper _b4ibutton,boolean _video) {
this.parent = parent;
this._b4ibutton = _b4ibutton;
this._video = _video;
}
b4a.example.mediachooser parent;
anywheresoftware.b4a.objects.B4XViewWrapper _b4ibutton;
boolean _video;
b4a.example.mediachooser._mediachooserresult _result = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
{
parent.__c.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = -1;
 //BA.debugLineNum = 276;BA.debugLine="Wait For (MediaFromContentChooser(Video)) Complet";
parent.__c.WaitFor("complete", ba, this, parent._mediafromcontentchooser(_video));
this.state = 1;
return;
case 1:
//C
this.state = -1;
_result = (b4a.example.mediachooser._mediachooserresult) result[0];
;
 //BA.debugLineNum = 277;BA.debugLine="Return Result";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(_result));return;};
 //BA.debugLineNum = 303;BA.debugLine="Return NO_RESULT 'ignore";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent._no_result));return;};
 //BA.debugLineNum = 304;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _choosevideo(anywheresoftware.b4a.objects.B4XViewWrapper _b4ibutton) throws Exception{
ResumableSub_ChooseVideo rsub = new ResumableSub_ChooseVideo(this,_b4ibutton);
rsub.resume(ba, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_ChooseVideo extends BA.ResumableSub {
public ResumableSub_ChooseVideo(b4a.example.mediachooser parent,anywheresoftware.b4a.objects.B4XViewWrapper _b4ibutton) {
this.parent = parent;
this._b4ibutton = _b4ibutton;
}
b4a.example.mediachooser parent;
anywheresoftware.b4a.objects.B4XViewWrapper _b4ibutton;
b4a.example.mediachooser._mediachooserresult _result = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
{
parent.__c.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = -1;
 //BA.debugLineNum = 249;BA.debugLine="Wait For (ChooseMediaFromGallery(B4iButton, True)";
parent.__c.WaitFor("complete", ba, this, parent._choosemediafromgallery(_b4ibutton,parent.__c.True));
this.state = 1;
return;
case 1:
//C
this.state = -1;
_result = (b4a.example.mediachooser._mediachooserresult) result[0];
;
 //BA.debugLineNum = 250;BA.debugLine="Return Result";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(_result));return;};
 //BA.debugLineNum = 251;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 3;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 9;BA.debugLine="Private ion As Object";
_ion = new Object();
 //BA.debugLineNum = 10;BA.debugLine="Private VideoRecorder As VideoRecordApp";
_videorecorder = new anywheresoftware.b4a.audio.AudioRecordApp.VideoRecordApp();
 //BA.debugLineNum = 11;BA.debugLine="Private FileProvider1 As FileProvider";
_fileprovider1 = new b4a.example.fileprovider();
 //BA.debugLineNum = 16;BA.debugLine="Type MediaChooserResult (Success As Boolean, Medi";
;
 //BA.debugLineNum = 17;BA.debugLine="Private TempFileIndex As Int";
_tempfileindex = 0;
 //BA.debugLineNum = 18;BA.debugLine="Private NO_RESULT As MediaChooserResult";
_no_result = new b4a.example.mediachooser._mediachooserresult();
 //BA.debugLineNum = 19;BA.debugLine="Private TempFolder As String";
_tempfolder = "";
 //BA.debugLineNum = 20;BA.debugLine="Private xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 21;BA.debugLine="Private mCallback As Object";
_mcallback = new Object();
 //BA.debugLineNum = 22;BA.debugLine="Private mEventName As String";
_meventname = "";
 //BA.debugLineNum = 23;BA.debugLine="Public Const PROGRESS_INDETERMINATE = -1, PROGRES";
_progress_indeterminate = (int) (-1);
_progress_show = (int) (-2);
_progress_hide = (int) (-3);
 //BA.debugLineNum = 24;BA.debugLine="End Sub";
return "";
}
public b4a.example.mediachooser._mediachooserresult  _createmediachooserresult(boolean _success,String _mediadir,String _mediafile,String _mime) throws Exception{
b4a.example.mediachooser._mediachooserresult _t1 = null;
 //BA.debugLineNum = 227;BA.debugLine="Private Sub CreateMediaChooserResult (Success As B";
 //BA.debugLineNum = 228;BA.debugLine="Dim t1 As MediaChooserResult";
_t1 = new b4a.example.mediachooser._mediachooserresult();
 //BA.debugLineNum = 229;BA.debugLine="t1.Initialize";
_t1.Initialize();
 //BA.debugLineNum = 230;BA.debugLine="t1.Success = Success";
_t1.Success /*boolean*/  = _success;
 //BA.debugLineNum = 231;BA.debugLine="t1.MediaDir = MediaDir";
_t1.MediaDir /*String*/  = _mediadir;
 //BA.debugLineNum = 232;BA.debugLine="t1.MediaFile = MediaFile";
_t1.MediaFile /*String*/  = _mediafile;
 //BA.debugLineNum = 233;BA.debugLine="t1.Mime = mime";
_t1.Mime /*String*/  = _mime;
 //BA.debugLineNum = 234;BA.debugLine="Return t1";
if (true) return _t1;
 //BA.debugLineNum = 235;BA.debugLine="End Sub";
return null;
}
public String  _deletetemporaryfiles() throws Exception{
String _f = "";
 //BA.debugLineNum = 238;BA.debugLine="Public Sub DeleteTemporaryFiles";
 //BA.debugLineNum = 239;BA.debugLine="For Each f As String In File.ListFiles(TempFolder";
{
final anywheresoftware.b4a.BA.IterableList group1 = __c.File.ListFiles(_tempfolder);
final int groupLen1 = group1.getSize()
;int index1 = 0;
;
for (; index1 < groupLen1;index1++){
_f = BA.ObjectToString(group1.Get(index1));
 //BA.debugLineNum = 240;BA.debugLine="If f.StartsWith(\"mediachooser-temp-\") Then";
if (_f.startsWith("mediachooser-temp-")) { 
 //BA.debugLineNum = 241;BA.debugLine="File.Delete(TempFolder, f)";
__c.File.Delete(_tempfolder,_f);
 };
 }
};
 //BA.debugLineNum = 244;BA.debugLine="End Sub";
return "";
}
public String  _detectimagemime(String _folder,String _filename) throws Exception{
anywheresoftware.b4a.objects.streams.File.InputStreamWrapper _in = null;
byte[] _b = null;
 //BA.debugLineNum = 47;BA.debugLine="Private Sub DetectImageMime (Folder As String, Fil";
 //BA.debugLineNum = 48;BA.debugLine="If File.Size(Folder, FileName) < 4 Then";
if (__c.File.Size(_folder,_filename)<4) { 
 //BA.debugLineNum = 49;BA.debugLine="Log(\"file size too small\")";
__c.LogImpl("940894466","file size too small",0);
 //BA.debugLineNum = 50;BA.debugLine="Return \"\"";
if (true) return "";
 };
 //BA.debugLineNum = 52;BA.debugLine="Dim in As InputStream = File.OpenInput(Folder, Fi";
_in = new anywheresoftware.b4a.objects.streams.File.InputStreamWrapper();
_in = __c.File.OpenInput(_folder,_filename);
 //BA.debugLineNum = 53;BA.debugLine="Dim b(4) As Byte";
_b = new byte[(int) (4)];
;
 //BA.debugLineNum = 54;BA.debugLine="ReadBytesFully(in, b, 4)";
_readbytesfully(_in,_b,(int) (4));
 //BA.debugLineNum = 55;BA.debugLine="in.Close";
_in.Close();
 //BA.debugLineNum = 56;BA.debugLine="If b(0) = (0xff).As(Byte) And b(1) = (0xd8).As(By";
if (_b[(int) (0)]==((byte) ((((int)0xff)))) && _b[(int) (1)]==((byte) ((((int)0xd8))))) { 
 //BA.debugLineNum = 57;BA.debugLine="Return \"image/jpeg\"";
if (true) return "image/jpeg";
 }else if(_b[(int) (0)]==((byte) ((((int)0x47)))) && _b[(int) (1)]==((byte) ((((int)0x49)))) && _b[(int) (2)]==((byte) ((((int)0x46))))) { 
 //BA.debugLineNum = 59;BA.debugLine="Return \"image/gif\"";
if (true) return "image/gif";
 }else {
 //BA.debugLineNum = 61;BA.debugLine="Return \"image/*\"";
if (true) return "image/*";
 };
 //BA.debugLineNum = 63;BA.debugLine="End Sub";
return "";
}
public String  _gettempfile() throws Exception{
 //BA.debugLineNum = 222;BA.debugLine="Private Sub GetTempFile As String 'ignore";
 //BA.debugLineNum = 223;BA.debugLine="TempFileIndex = TempFileIndex + 1";
_tempfileindex = (int) (_tempfileindex+1);
 //BA.debugLineNum = 224;BA.debugLine="Return \"mediachooser-temp-\" & TempFileIndex";
if (true) return "mediachooser-temp-"+BA.NumberToString(_tempfileindex);
 //BA.debugLineNum = 225;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba,Object _callbackpage,String _eventname) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 27;BA.debugLine="Public Sub Initialize (CallbackPage As Object, Eve";
 //BA.debugLineNum = 28;BA.debugLine="mCallback = CallbackPage";
_mcallback = _callbackpage;
 //BA.debugLineNum = 29;BA.debugLine="mEventName = EventName";
_meventname = _eventname;
 //BA.debugLineNum = 30;BA.debugLine="NO_RESULT = CreateMediaChooserResult(False, \"\", \"";
_no_result = _createmediachooserresult(__c.False,"","",BA.NumberToString(0));
 //BA.debugLineNum = 32;BA.debugLine="VideoRecorder.Initialize(\"VideoRecorder\")";
_videorecorder.Initialize("VideoRecorder");
 //BA.debugLineNum = 33;BA.debugLine="FileProvider1.Initialize";
_fileprovider1._initialize /*String*/ (ba);
 //BA.debugLineNum = 34;BA.debugLine="TempFolder = FileProvider1.SharedFolder";
_tempfolder = _fileprovider1._sharedfolder /*String*/ ;
 //BA.debugLineNum = 44;BA.debugLine="DeleteTemporaryFiles";
_deletetemporaryfiles();
 //BA.debugLineNum = 45;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _mediafromcontentchooser(boolean _video) throws Exception{
ResumableSub_MediaFromContentChooser rsub = new ResumableSub_MediaFromContentChooser(this,_video);
rsub.resume(ba, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_MediaFromContentChooser extends BA.ResumableSub {
public ResumableSub_MediaFromContentChooser(b4a.example.mediachooser parent,boolean _video) {
this.parent = parent;
this._video = _video;
}
b4a.example.mediachooser parent;
boolean _video;
anywheresoftware.b4a.phone.Phone.ContentChooser _cc = null;
boolean _unused = false;
boolean _success = false;
String _dir = "";
String _filename = "";
String _targetfilename = "";
boolean[] _complete = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
{
parent.__c.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = 1;
 //BA.debugLineNum = 142;BA.debugLine="Dim cc As ContentChooser";
_cc = new anywheresoftware.b4a.phone.Phone.ContentChooser();
 //BA.debugLineNum = 143;BA.debugLine="cc.Initialize(\"cc\")";
_cc.Initialize("cc");
 //BA.debugLineNum = 144;BA.debugLine="Wait For (StartForegroundService) Complete (unuse";
parent.__c.WaitFor("complete", ba, this, parent._startforegroundservice());
this.state = 11;
return;
case 11:
//C
this.state = 1;
_unused = (Boolean) result[0];
;
 //BA.debugLineNum = 145;BA.debugLine="If Video Then";
if (true) break;

case 1:
//if
this.state = 6;
if (_video) { 
this.state = 3;
}else {
this.state = 5;
}if (true) break;

case 3:
//C
this.state = 6;
 //BA.debugLineNum = 146;BA.debugLine="cc.Show(\"video/*\", \"Choose video\")";
_cc.Show(ba,"video/*","Choose video");
 if (true) break;

case 5:
//C
this.state = 6;
 //BA.debugLineNum = 148;BA.debugLine="cc.Show(\"image/*\", \"Choose image\")";
_cc.Show(ba,"image/*","Choose image");
 if (true) break;

case 6:
//C
this.state = 7;
;
 //BA.debugLineNum = 150;BA.debugLine="Wait For CC_Result (Success As Boolean, Dir As St";
parent.__c.WaitFor("cc_result", ba, this, null);
this.state = 12;
return;
case 12:
//C
this.state = 7;
_success = (Boolean) result[0];
_dir = (String) result[1];
_filename = (String) result[2];
;
 //BA.debugLineNum = 151;BA.debugLine="StopForegroundService";
parent._stopforegroundservice();
 //BA.debugLineNum = 152;BA.debugLine="If Success Then";
if (true) break;

case 7:
//if
this.state = 10;
if (_success) { 
this.state = 9;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 153;BA.debugLine="Dim TargetFileName As String = GetTempFile";
_targetfilename = parent._gettempfile();
 //BA.debugLineNum = 154;BA.debugLine="Dim Complete(1) As Boolean";
_complete = new boolean[(int) (1)];
;
 //BA.debugLineNum = 155;BA.debugLine="MonitorTargetFile(TargetFileName, 0, Complete)";
parent._monitortargetfile(_targetfilename,(long) (0),_complete);
 //BA.debugLineNum = 156;BA.debugLine="Wait For (File.CopyAsync(Dir, FileName, TempFold";
parent.__c.WaitFor("complete", ba, this, parent.__c.File.CopyAsync(ba,_dir,_filename,parent._tempfolder,_targetfilename));
this.state = 13;
return;
case 13:
//C
this.state = 10;
_success = (Boolean) result[0];
;
 //BA.debugLineNum = 157;BA.debugLine="Complete(0) = True";
_complete[(int) (0)] = parent.__c.True;
 //BA.debugLineNum = 158;BA.debugLine="Return CreateMediaChooserResult(True, TempFolder";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent._createmediachooserresult(parent.__c.True,parent._tempfolder,_targetfilename,BA.ObjectToString(((_video) ? ((Object)("video/*")) : ((Object)(parent._detectimagemime(parent._tempfolder,_targetfilename))))))));return;};
 if (true) break;

case 10:
//C
this.state = -1;
;
 //BA.debugLineNum = 160;BA.debugLine="Return NO_RESULT";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent._no_result));return;};
 //BA.debugLineNum = 161;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _cc_result(boolean _success,String _dir,String _filename) throws Exception{
}
public void  _monitortargetfile(String _targetfile,long _totalsize,boolean[] _complete) throws Exception{
ResumableSub_MonitorTargetFile rsub = new ResumableSub_MonitorTargetFile(this,_targetfile,_totalsize,_complete);
rsub.resume(ba, null);
}
public static class ResumableSub_MonitorTargetFile extends BA.ResumableSub {
public ResumableSub_MonitorTargetFile(b4a.example.mediachooser parent,String _targetfile,long _totalsize,boolean[] _complete) {
this.parent = parent;
this._targetfile = _targetfile;
this._totalsize = _totalsize;
this._complete = _complete;
}
b4a.example.mediachooser parent;
String _targetfile;
long _totalsize;
boolean[] _complete;
int _prevvalue = 0;
int _newvalue = 0;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 308;BA.debugLine="RaiseProgressEvent(PROGRESS_SHOW)";
parent._raiseprogressevent(parent._progress_show);
 //BA.debugLineNum = 309;BA.debugLine="Dim PrevValue As Int = 0";
_prevvalue = (int) (0);
 //BA.debugLineNum = 310;BA.debugLine="Do While Complete(0) = False";
if (true) break;

case 1:
//do while
this.state = 13;
while (_complete[(int) (0)]==parent.__c.False) {
this.state = 3;
if (true) break;
}
if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 311;BA.debugLine="Dim NewValue As Int";
_newvalue = 0;
 //BA.debugLineNum = 312;BA.debugLine="If NewValue > 0 Then";
if (true) break;

case 4:
//if
this.state = 9;
if (_newvalue>0) { 
this.state = 6;
}else {
this.state = 8;
}if (true) break;

case 6:
//C
this.state = 9;
 //BA.debugLineNum = 313;BA.debugLine="NewValue = Round(File.Size(TempFolder, TargetFi";
_newvalue = (int) (parent.__c.Round(parent.__c.File.Size(parent._tempfolder,_targetfile)/(double)_totalsize*100));
 if (true) break;

case 8:
//C
this.state = 9;
 //BA.debugLineNum = 315;BA.debugLine="NewValue = PROGRESS_INDETERMINATE";
_newvalue = parent._progress_indeterminate;
 if (true) break;
;
 //BA.debugLineNum = 317;BA.debugLine="If NewValue <> PrevValue Then";

case 9:
//if
this.state = 12;
if (_newvalue!=_prevvalue) { 
this.state = 11;
}if (true) break;

case 11:
//C
this.state = 12;
 //BA.debugLineNum = 318;BA.debugLine="RaiseProgressEvent(NewValue)";
parent._raiseprogressevent(_newvalue);
 //BA.debugLineNum = 319;BA.debugLine="PrevValue = NewValue";
_prevvalue = _newvalue;
 if (true) break;

case 12:
//C
this.state = 1;
;
 //BA.debugLineNum = 321;BA.debugLine="Sleep(50)";
parent.__c.Sleep(ba,this,(int) (50));
this.state = 14;
return;
case 14:
//C
this.state = 1;
;
 if (true) break;

case 13:
//C
this.state = -1;
;
 //BA.debugLineNum = 323;BA.debugLine="RaiseProgressEvent(PROGRESS_HIDE)";
parent._raiseprogressevent(parent._progress_hide);
 //BA.debugLineNum = 324;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _raiseerrorevent(String _key,String _message) throws Exception{
 //BA.debugLineNum = 332;BA.debugLine="Private Sub RaiseErrorEvent (Key As String, Messag";
 //BA.debugLineNum = 333;BA.debugLine="If xui.SubExists(mCallback, mEventName & \"_error\"";
if (_xui.SubExists(ba,_mcallback,_meventname+"_error",(int) (2))) { 
 //BA.debugLineNum = 334;BA.debugLine="CallSubDelayed3(mCallback, mEventName & \"_error\"";
__c.CallSubDelayed3(ba,_mcallback,_meventname+"_error",(Object)(_key),(Object)(_message));
 };
 //BA.debugLineNum = 336;BA.debugLine="End Sub";
return "";
}
public String  _raiseprogressevent(int _value) throws Exception{
 //BA.debugLineNum = 326;BA.debugLine="Private Sub RaiseProgressEvent (Value As Int)";
 //BA.debugLineNum = 327;BA.debugLine="If xui.SubExists(mCallback, mEventName & \"_progre";
if (_xui.SubExists(ba,_mcallback,_meventname+"_progress",(int) (1))) { 
 //BA.debugLineNum = 328;BA.debugLine="CallSubDelayed2(mCallback, mEventName & \"_progre";
__c.CallSubDelayed2(ba,_mcallback,_meventname+"_progress",(Object)(_value));
 };
 //BA.debugLineNum = 330;BA.debugLine="End Sub";
return "";
}
public byte[]  _readbytesfully(anywheresoftware.b4a.objects.streams.File.InputStreamWrapper _in,byte[] _data,int _len) throws Exception{
int _count = 0;
int _read = 0;
 //BA.debugLineNum = 65;BA.debugLine="Private Sub ReadBytesFully(In As InputStream, Data";
 //BA.debugLineNum = 66;BA.debugLine="Dim count = 0, Read As Int";
_count = (int) (0);
_read = 0;
 //BA.debugLineNum = 67;BA.debugLine="Do While count < Len And Read > -1";
while (_count<_len && _read>-1) {
 //BA.debugLineNum = 68;BA.debugLine="Read = In.ReadBytes(Data, count, Len - count)";
_read = _in.ReadBytes(_data,_count,(int) (_len-_count));
 //BA.debugLineNum = 69;BA.debugLine="count = count + Read";
_count = (int) (_count+_read);
 }
;
 //BA.debugLineNum = 71;BA.debugLine="Return Data";
if (true) return _data;
 //BA.debugLineNum = 72;BA.debugLine="End Sub";
return null;
}
public String  _startactivityforresult(anywheresoftware.b4a.objects.IntentWrapper _i) throws Exception{
anywheresoftware.b4j.object.JavaObject _jo = null;
 //BA.debugLineNum = 134;BA.debugLine="Private Sub StartActivityForResult(i As Intent)";
 //BA.debugLineNum = 135;BA.debugLine="Dim jo As JavaObject = Me";
_jo = new anywheresoftware.b4j.object.JavaObject();
_jo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(this));
 //BA.debugLineNum = 136;BA.debugLine="jo = jo.RunMethod(\"getBA\", Null)";
_jo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_jo.RunMethod("getBA",(Object[])(__c.Null))));
 //BA.debugLineNum = 137;BA.debugLine="ion = jo.CreateEvent(\"anywheresoftware.b4a.IOnAct";
_ion = _jo.CreateEvent(ba,"anywheresoftware.b4a.IOnActivityResult","ion",__c.Null);
 //BA.debugLineNum = 138;BA.debugLine="jo.RunMethod(\"startActivityForResult\", Array(ion,";
_jo.RunMethod("startActivityForResult",new Object[]{_ion,(Object)(_i.getObject())});
 //BA.debugLineNum = 139;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _startforegroundservice() throws Exception{
ResumableSub_StartForegroundService rsub = new ResumableSub_StartForegroundService(this);
rsub.resume(ba, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_StartForegroundService extends BA.ResumableSub {
public ResumableSub_StartForegroundService(b4a.example.mediachooser parent) {
this.parent = parent;
}
b4a.example.mediachooser parent;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
{
parent.__c.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = 1;
 //BA.debugLineNum = 118;BA.debugLine="If B4XPages.GetManager.IsForeground = False Then";
if (true) break;

case 1:
//if
this.state = 6;
if (parent._b4xpages._getmanager /*b4a.example.b4xpagesmanager*/ (parent.getActivityBA())._isforeground /*boolean*/ ==parent.__c.False) { 
this.state = 3;
;}if (true) break;

case 3:
//C
this.state = 6;
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent.__c.True));return;};
if (true) break;

case 6:
//C
this.state = 7;
;
 //BA.debugLineNum = 119;BA.debugLine="If IsPaused(KeepRunningService) Then";
if (true) break;

case 7:
//if
this.state = 10;
if (parent.__c.IsPaused(ba,(Object)(parent._keeprunningservice.getObject()))) { 
this.state = 9;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 120;BA.debugLine="StartService(KeepRunningService)";
parent.__c.StartService(ba,(Object)(parent._keeprunningservice.getObject()));
 if (true) break;
;
 //BA.debugLineNum = 122;BA.debugLine="Do While IsPaused(KeepRunningService)";

case 10:
//do while
this.state = 13;
while (parent.__c.IsPaused(ba,(Object)(parent._keeprunningservice.getObject()))) {
this.state = 12;
if (true) break;
}
if (true) break;

case 12:
//C
this.state = 10;
 //BA.debugLineNum = 123;BA.debugLine="Sleep(10)";
parent.__c.Sleep(ba,this,(int) (10));
this.state = 14;
return;
case 14:
//C
this.state = 10;
;
 if (true) break;

case 13:
//C
this.state = -1;
;
 //BA.debugLineNum = 125;BA.debugLine="CallSub(KeepRunningService, \"Start\")";
parent.__c.CallSubNew(ba,(Object)(parent._keeprunningservice.getObject()),"Start");
 //BA.debugLineNum = 126;BA.debugLine="Return True";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent.__c.True));return;};
 //BA.debugLineNum = 127;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _stopforegroundservice() throws Exception{
 //BA.debugLineNum = 129;BA.debugLine="Private Sub StopForegroundService";
 //BA.debugLineNum = 130;BA.debugLine="If IsPaused(KeepRunningService) Then Return";
if (__c.IsPaused(ba,(Object)(_keeprunningservice.getObject()))) { 
if (true) return "";};
 //BA.debugLineNum = 131;BA.debugLine="CallSub(KeepRunningService, \"Stop\")";
__c.CallSubNew(ba,(Object)(_keeprunningservice.getObject()),"Stop");
 //BA.debugLineNum = 132;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
