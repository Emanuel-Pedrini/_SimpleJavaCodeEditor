package _EditorMain;
import java.util.HashMap;
import java.util.Map;
public class _EditorMain_BasicText 
{
    Integer _Setter_;
    Integer _NumberOfLines_;
    Integer _NumberOfChars_;

    Map<Integer, _EditorMain_BasicLine> _LinesContent_;
    
    public _EditorMain_BasicText()
    {
        this._LinesContent_ = new HashMap<>();
        this._Setter_ = 0;
        this._NumberOfLines_ = 0;
        this._NumberOfChars_ = 0;
    }
    public void Function_Append(_EditorMain_BasicLine _Line)
    {
            this._LinesContent_.put(this._Setter_, _Line);
            this._Setter_ += 1;
            this._NumberOfLines_ += 1;
            this._NumberOfChars_ += _Line.Function_Length();
    }

    public _EditorMain_BasicLine Function_getLine(Integer _LineNumber)
    {
        return this._LinesContent_.get(_LineNumber);
    }

}
