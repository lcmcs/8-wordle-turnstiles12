package src.main;
public class WordleResponse {
    char c;
    int index;
    LetterResponse resp;
    public WordleResponse(char c, int i, LetterResponse lr) {
        this.c = c;
        index = i;
        resp = lr;
    }
    public char getC() {
        return c;
    }
    public void setC(char c) {
        this.c = c;
    }
    public int getIndex() {
        return index;
    }
    public void setIndex(int index) {
        this.index = index;
    }
    public LetterResponse getResp() {
        return resp;
    }
    public void setResp(LetterResponse resp) {
        this.resp = resp;
    }
}
