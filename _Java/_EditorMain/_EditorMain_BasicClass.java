package _EditorMain;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;

public class _EditorMain_BasicClass 
{
    Path _ArchivePath;
    _EditorMain_BasicText _EditorText;
    String _UserLineText;
    _EditorMain_BasicLine _UserLine;
    Map<String, Function<Scanner, Integer>>_Keywords_;
    
    public _EditorMain_BasicClass()
    {
        this._ArchivePath = Paths.get("Hello.txt");
        this._EditorText = new _EditorMain_BasicText();
        this._Keywords_ = new HashMap<>
        (
        Map.of
            (
            "exit", this::Function_CloseScanner, 
            "save", this::Function_EditorSaveFile
            )
        );
    }

    public void PlaceholderFunction_StartConsoleEditor()
    {
        while (true) {
            Scanner _TextScanner = new Scanner(System.in);
            this._UserLineText = _TextScanner.nextLine();
            String _ForCommandOnlyLine = _UserLineText.strip().toLowerCase().replaceAll(" ", ",");

            if (_ForCommandOnlyLine.startsWith("dory,")) 
            {
                String[] _LineCommands;
                String _Command;
                for (Integer _Interator = 0;_Interator <= (_UserLineText.length() - 1);_Interator += 1)
                {
                    _LineCommands = _ForCommandOnlyLine.split(",");
                }
                if ((this._Keywords_.get(_UserLineText).apply(_TextScanner)) == 0) {
                    break;
                }
            }

            else if (!this._Keywords_.containsKey(_UserLineText)) {
                this._UserLine = new _EditorMain_BasicLine(_UserLineText, _EditorText._Setter_);
                this._EditorText.Function_Append(_UserLine);
            }

        }
    }

    public static Integer Function_SaveTextFile(Path _ArchivePath, String _StringText)
    {
        try {
            Files.write(_ArchivePath, Collections.singletonList(_StringText));
            return 1;
            } 
        catch (IOException e) 
            {
            return 0;
            }
    }

    public Integer Function_EditorSaveFile(Scanner _Scanner) {
        String _Content = "";
        for (Integer _Interator = 0 ; _Interator <= (this._EditorText._NumberOfLines_ - 1); _Interator += 1) {
            _EditorMain_BasicLine _Line = this._EditorText.Function_getLine(_Interator);
            _Content = _Content.concat(_Line._LineContent_);
        }
        Function_SaveTextFile(this._ArchivePath, _Content);
        return 1;
    }

    public Integer Function_CloseScanner(Scanner _Scanner) {
        _Scanner.close();
        return 0;
    }
}
