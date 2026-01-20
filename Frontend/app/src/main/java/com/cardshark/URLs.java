package com.cardshark;

/**
 * This class holds the URLs that link to the server.
 */
public class URLs {
    private static final String ROOT_URL = "coms-309-009.class.las.iastate.edu:8080/";
    private static final String WEBSOCKET_REQUEST_URL = "ws://";
    private static final String HTTP_REQUEST_URL = "http://";
    private static final String USER_URL = HTTP_REQUEST_URL + ROOT_URL + "user/";
    private static final String LOBBY_URL = HTTP_REQUEST_URL + ROOT_URL + "lobby/";

    public static final String TEST_URL = "https://f8ef6164-75a8-422f-b0a9-7539c426b891.mock.pstmn.io/";
    //public static final String TEST_SEARCH = TEST_URL + "search";
    //public static final String TEST_GETPROFILE = TEST_URL + "getProfile";
    //public static final String TEST_LOGIN = TEST_URL + "login";
    public static final String TEST_GETCARDS = TEST_URL + "card/all";
    public static final String TEST_CREATEDECK = TEST_URL + "deck/create/userID?playerDeckId=";
    public static final String TEST_GETDECK = TEST_URL + "getDecks";
    public static final String TEST_ADDCARD = TEST_URL + "deck/addCard?card=";

    public static final String URL_REGISTER = USER_URL + "add?";
    public static final String URL_LOGIN = USER_URL + "getByUsername/";
    public static final String URL_SEARCH = USER_URL + "search?keyword=";
    public static final String URL_GETDECKS = USER_URL + "deck/allForUser/";
    public static final String URL_CREATE_EMPTY_DECK = USER_URL + "deck/createEmpty/";
    public static final String URL_CREATEDECK = USER_URL + "deck/create/";
    public static final String URL_ADDCARD = USER_URL + "deck/add?deckId=";
    public static final String URL_REMOVECARD = USER_URL + "card/removeCard?deckId=";
    public static final String URL_GETCARDS = USER_URL + "card/all";
    public static final String URL_SETDECK = USER_URL + "setDeck";
    public static final String URL_EDITPROFILE = USER_URL + "edit/";
    public static final String URL_DELETEPROFILE = USER_URL + "deleteById/";

    public static final String URL_JOINLOBBY = LOBBY_URL + "join?lobbyId=";
    public static final String URL_CREATELOBBY = LOBBY_URL + "create?lobbyHost=";
    public static final String URL_FULL_LOBBY = LOBBY_URL + "isLobbyFull?lobbyId=";
    public static final String URL_GETLEADERS = USER_URL + "leaders";

    public static final String URL_GAME = HTTP_REQUEST_URL + ROOT_URL + "game/";

    public static final String CREATE_LOBBY_TEST_ROOT = "https://920122f6-66b6-4a9d-824b-5d78e752bd34.mock.pstmn.io/";
    public static final String TEST_LEADERBOARD = "https://0b9e04b5-fe62-4454-84a7-fe2a854ea957.mock.pstmn.io/" + "leaderboard";
    public static final String TEST_JOINLOBBY = CREATE_LOBBY_TEST_ROOT + "lobby/find?lobbyId=";
    public static final String TEST_CREATELOBBY = CREATE_LOBBY_TEST_ROOT + "lobby/create?lobbyId=";
    public static final String TEST_ISLOBBYFULL = CREATE_LOBBY_TEST_ROOT + "lobby/isLobbyFull?lobbyId=";
}
