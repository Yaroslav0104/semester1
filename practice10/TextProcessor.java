package semester1.practice10;

interface TextProcessor {
    String process(String text);
}
interface ReversibleProcessor extends TextProcessor {
    String reverseProcess(String text);
}

class WhitespaceTrimmerProcessor implements TextProcessor {
    @Override
    public String process(String text) {
        return text.trim().replaceAll("\\s+", " ");
    }
}

class CaesarCipherProcessor implements ReversibleProcessor {
    private final int shift;

    public CaesarCipherProcessor(int shift) { this.shift = shift; }

    @Override
    public String process(String text) { return shiftText(text, shift); }
    @Override
    public String reverseProcess(String text) { return shiftText(text, -shift); }

    private String shiftText(String s, int k) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) sb.append((char) (c + k));
        return sb.toString();
    }
}
