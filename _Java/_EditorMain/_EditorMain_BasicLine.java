package _EditorMain;
public class _EditorMain_BasicLine {

    String _LineContent_;
    Integer _LineNumber_;

    public _EditorMain_BasicLine(String _LineContent_Parameter, Integer _LineNumber_Parameter)
    {
        this._LineContent_ = _LineContent_Parameter + "\n";
        this._LineNumber_ = _LineNumber_Parameter;
    }
    public Integer Function_Length()
    {
        return this._LineContent_.length();
    }
}

