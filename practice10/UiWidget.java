package semester1.practice10;

abstract class UiWidget {
    protected String id;
    protected int width;
    protected int height;

    public UiWidget(String id, int width, int height) {
        this.id = id;
        this.width = width;
        this.height = height;
    }

    public abstract String renderHtml();
}
class ButtonWidget extends UiWidget {
    private final String label;

    public ButtonWidget(String id, int width, int height, String label) {
        super(id, width, height);
        this.label = label;
    }

    @Override
    public String renderHtml() {
        return String.format("<button id='%s' style='width:%dpx;height:%dpx'>%s</button>", id, width, height, label);
    }
}

class TextInputWidget extends UiWidget {
    private final String placeholder;

    public TextInputWidget(String id, int width, int height, String placeholder) {
        super(id, width, height);
        this.placeholder = placeholder;
    }

    @Override
    public String renderHtml() {
        return String.format("<input id='%s' placeholder='%s' style='width:%dpx;height:%dpx'/>", id, placeholder, width, height);
    }
}

class ProgressBarWidget extends UiWidget {
    private final int progressPercent;

    public ProgressBarWidget(String id, int width, int height, int progressPercent) {
        super(id, width, height);
        this.progressPercent = Math.max(0, Math.min(100, progressPercent));
    }

    @Override
    public String renderHtml() {
        return String.format("<progress id='%s' value='%d' max='100' style='width:%dpx;height:%dpx'></progress>",
                id, progressPercent, width, height);
    }
}
