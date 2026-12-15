package ec.com.simpsonsapp.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class SimpsonCharacter implements Serializable {
    private static final long serialVersionUID = 1L;

    @SerializedName("quote")
    private String quote;

    @SerializedName("character")
    private String character;

    @SerializedName("image")
    private String image;

    @SerializedName("characterDirection")
    private String characterDirection;

    public SimpsonCharacter() {
    }

    public SimpsonCharacter(String quote, String character, String image, String characterDirection) {
        this.quote = quote;
        this.character = character;
        this.image = image;
        this.characterDirection = characterDirection;
    }

    public String getQuote() {
        return quote;
    }

    public void setQuote(String quote) {
        this.quote = quote;
    }

    public String getCharacter() {
        return character;
    }

    public void setCharacter(String character) {
        this.character = character;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getCharacterDirection() {
        return characterDirection;
    }

    public void setCharacterDirection(String characterDirection) {
        this.characterDirection = characterDirection;
    }
}