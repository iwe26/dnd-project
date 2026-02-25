package view;

import utils.callbacks.MessageCallback;

public abstract class View {

    public abstract void display(String msg);
    public MessageCallback getCallback() {
        // equivalent to (String message) -> this.display(message)
        // basically calling the display method from a MessageCallback, instead of the View itself
        // which eliminates any direct connection between the presentation and the business layers.
        return this::display;
    }
}
