package com.cardshark.view.deck;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.appcompat.widget.Toolbar;


import com.cardshark.control.DeckController;
import com.cardshark.model.cardsystem.Card;
import com.cardshark.model.user.User;
import com.cardshark.view.BasicActivityFunctionality;
import com.cardshark.view.user.EditProfileActivity;
import com.cardshark.view.user.ProfileActivity;
import com.example.cardshark.R;
import com.cardshark.SharedPrefManager;

import java.util.ArrayList;


public class EditDeckActivity extends BasicActivityFunctionality implements View.OnClickListener {

    Button deck1BTN, deck2BTN, deck3BTN, createDeckBTN, addToDeckBTN;
    Toolbar toolbar;
    Intent intent;
    TextView decksTV;
    DeckController deckController;
    ArrayList<Card> cardList;
    ArrayList<CheckBox> checkBoxes;
    String cards;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deck);
        if(SharedPrefManager.getInstance(this).isLoggedIn()) {
            User user = SharedPrefManager.getInstance(this).getUser();
            toolbar = findViewById(R.id.toolbar);
            setSupportActionBar(toolbar);
            checkBoxes = new ArrayList<CheckBox>();

            decksTV = findViewById(R.id.decksTV);

            CheckBox terrasparkCB = findViewById(R.id.terrasparkCB);
            checkBoxes.add(terrasparkCB);
            CheckBox earthshakerCB = findViewById(R.id.earthshakerCB);
            checkBoxes.add(earthshakerCB);
            CheckBox skyward_dragonCB = findViewById(R.id.skyward_dragonCB);
            checkBoxes.add(skyward_dragonCB);
            CheckBox shattered_kightCB = findViewById(R.id.shattered_knightCB);
            checkBoxes.add(shattered_kightCB);
            CheckBox tendril_of_the_darkCB = findViewById(R.id.tendril_of_the_darkCB);
            checkBoxes.add(tendril_of_the_darkCB);
            CheckBox no_name = findViewById(R.id.no_nameCB);
            checkBoxes.add(no_name);
            CheckBox abstract_beautyCB = findViewById(R.id.abstract_beautyCB);
            checkBoxes.add(abstract_beautyCB);
            CheckBox remanientCB = findViewById(R.id.reminientCB);
            checkBoxes.add(remanientCB);
            CheckBox vessel_of_chaosCB = findViewById(R.id.vessel_of_chaosCB);
            checkBoxes.add(vessel_of_chaosCB);
            CheckBox soul_breaketCB = findViewById(R.id.soul_breakerCB);
            checkBoxes.add(soul_breaketCB);
            CheckBox missing_noCB = findViewById(R.id.missing_noCB);
            checkBoxes.add(missing_noCB);
            CheckBox firestormCB = findViewById(R.id.firestormCB);
            checkBoxes.add(firestormCB);
            CheckBox dimensional_destabilizerCB = findViewById(R.id.dimension_destabilizerCB);
            checkBoxes.add(dimensional_destabilizerCB);
            CheckBox time_ripperCB = findViewById(R.id.time_ripperCB);
            checkBoxes.add(time_ripperCB);
            CheckBox chaos_riseCB = findViewById(R.id.chaos_riseCB);
            checkBoxes.add(chaos_riseCB);
            CheckBox primordial_energyCB = findViewById(R.id.primordial_energyCB);
            checkBoxes.add(primordial_energyCB);
            CheckBox leyline_energizerCB = findViewById(R.id.leyline_energizerCB);
            checkBoxes.add(leyline_energizerCB);
            CheckBox hellfireCB = findViewById(R.id.hellfireCB);
            checkBoxes.add(hellfireCB);
            CheckBox slowCB = findViewById(R.id.slowCB);
            checkBoxes.add(slowCB);
            CheckBox energy_vampireCB = findViewById(R.id.energy_vampireCB);
            checkBoxes.add(energy_vampireCB);
            CheckBox rupture_of_soulCB = findViewById(R.id.rupture_of_soulCB);
            checkBoxes.add(rupture_of_soulCB);
            CheckBox rebirth_of_soul = findViewById(R.id.rebirth_of_soulCB);
            checkBoxes.add(rebirth_of_soul);
            CheckBox death_of_soulCB = findViewById(R.id.death_of_soulCB);
            checkBoxes.add(death_of_soulCB);
            CheckBox windCB = findViewById(R.id.windCB);
            checkBoxes.add(windCB);
            CheckBox airCB = findViewById(R.id.airCB);
            checkBoxes.add(airCB);

            deck1BTN = findViewById(R.id.deck1BTN);
            deck2BTN = findViewById(R.id.deck2BTN);
            deck3BTN = findViewById(R.id.deck3BTN);
            createDeckBTN = findViewById(R.id.createDeckBTN);
            addToDeckBTN = findViewById(R.id.addToDeckBTN);

            deck1BTN.setOnClickListener(this);
            deck2BTN.setOnClickListener(this);
            deck3BTN.setOnClickListener(this);
            createDeckBTN.setOnClickListener(this);
            addToDeckBTN.setOnClickListener(this);

            deckController = new DeckController(this, user);
            deckController.displayDecks(decksTV);

        }
    }

    @Override
    public void onClick(View view) {
        if (view.equals(deck1BTN)) {
            intent = new Intent(EditDeckActivity.this, Deck1Activity.class);
            startActivity(intent);
        }
        if (view.equals(deck2BTN)) {
            intent = new Intent(EditDeckActivity.this, Deck2Activity.class);
            startActivity(intent);
        }
        if (view.equals(deck3BTN)) {
            intent = new Intent(EditDeckActivity.this, Deck3Activity.class);
            startActivity(intent);
        }
        if (view.equals(createDeckBTN)) {
            cardList = deckController.getCheckedCards(checkBoxes);
            cards = deckController.getCheckedCardsId(checkBoxes);
            deckController.createDeck(1, cardList, cards);
            deckController.displayDecks(decksTV);
            deckController.deselectCards(checkBoxes);
        }
        if (view.equals(addToDeckBTN)) {
            cards = deckController.getCheckedCardsId(checkBoxes);
            deckController.addCard(1, cards);
            deckController.deselectCards(checkBoxes);
        }
    }
}
