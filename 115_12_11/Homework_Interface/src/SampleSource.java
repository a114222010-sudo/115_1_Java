// 介面：SampleSource（樣本來源）
// 意義：能提供樣本數量的資料來源（探測車或樣本盒都能實作）。
public interface SampleSource {
    // TODO 3a：宣告取得樣本數的方法（回傳非負整數、讀取不改變狀態）。
    int getSamples();
}
