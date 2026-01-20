package com.cardshark.control;

import android.app.Activity;
import android.util.Log;
import android.widget.CheckBox;
import android.widget.TextView;

import com.cardshark.model.cardsystem.Card;
import com.cardshark.model.cardsystem.DeckModel;
import com.cardshark.model.user.User;

import java.util.ArrayList;

/**
 * Class that controls the server requests in DeckModel.
 * @author Nathan Baughman
 */
public class DeckController {

    /**
     * Instance variable that holds the current activity object, allowing DeckController to be implemented
     * from any activity class.
     */
    Activity deckController;

    /**
     * Instance variable that holds the DeckModel object.
     */
    DeckModel deckModel;

    /**
     * Instance variable that holds the logged in user information.
     */
    User user;

    /**
     * Constructs DeckController from activity and user. Creates a new instance of DeckModel
     * @param activity - Current activity, type:Activity.
     * @param user - Current user, type:User.
     */
    public DeckController(Activity activity, User user) {
        this.deckController = activity;
        this.user = user;
        this.deckModel = new DeckModel(activity, user);
    }

    /**
     * Controls the creation of deck from given deckId and cardList
     * @param deckId - ID number of the deck to be created. Must be 1, 2, or 3, type:int.
     * @param cardList - List of card objects to be put in the deck, type:ArrayList.
     */
    public void createDeck(int deckId, ArrayList<Card> cardList, String cards) {
        deckModel.createDeck(deckId, cardList, cards);
    }

    /**
     * Gets all the user's decks.
     * @param textView - TextView object that will display the decks
     */
    public void displayDecks(TextView textView) {
        deckModel.getDecks(textView);
    }

    /**
     * Controls the addition of a card to the deck with deckId.
     * @param deckId - ID number of the deck to be added to. Must be 1, 2, or 3, type:int.
     * @param cards - String of Card IDs to be added, type:String.
     */
    public void addCard(int deckId, String cards) {
        Log.d("AddCardInts", cards);
        deckModel.addCardsToDeck(deckId, cards);
    }

    /**
     * Controls the removal of a card from the deck with deckId.
     * @param deckId - ID number of the deck to be removed from. Must be 1, 2, or 3, type:int.
     * @param card - Card to be removed, type:Card.
     */
    public void removeCard(int deckId, Card card) {
        deckModel.removeCardFromDeck(deckId, card);
    }

    public ArrayList<Card> getCheckedCards(ArrayList<CheckBox> checkBoxes) {
        ArrayList<Card> cardList = new ArrayList<Card>();
        int i = 0;
        while (i < checkBoxes.size()) {
            if (checkBoxes.get(i).isChecked()) {
                Card card = new Card(i);
                cardList.add(card);
            }
            ++i;
        }
        return cardList;
    }

    public String getCheckedCardsId(ArrayList<CheckBox> checkBoxes) {
        int[] cards = new int[checkBoxes.size()];
        String cardsStr = "";
        int i = 0;
        int j = 0;
        while (i < checkBoxes.size()) {
            if (checkBoxes.get(i).isChecked()) {
                cards[j] = i + 1;
                ++j;
            }
            ++i;
        }
        int k = 0;
        while (k < cards.length - 1) {
            cardsStr += cards[k] + ",";
            if (cards[k+2] == 0) {
                break;
            }
            ++k;
        }
        cardsStr += cards[k + 1];
        return cardsStr;
    }

    public void deselectCards(ArrayList<CheckBox> checkBoxes) {
        int i = 0;
        while (i < checkBoxes.size()) {
            if (checkBoxes.get(i).isChecked()) {
                checkBoxes.get(i).setChecked(false);
            }
            ++i;
        }
    }
}
