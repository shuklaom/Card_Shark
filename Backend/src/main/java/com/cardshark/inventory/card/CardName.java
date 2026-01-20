package main.java.com.cardshark.inventory.card;

/**
 * 
 * 
 * @author Om Shukla and Brent Martin
 */
public enum CardName {
	Terraspark 					(1, 	CardType.ANOMALY, 	100, 		1, 		300,	""),
	Earthshaker 				(2, 	CardType.ANOMALY, 	13000, 		2100, 	1231,	""),
	Skyward_Dragon 				(3, 	CardType.ANOMALY, 	12414, 		41, 	13,		""),
	Shattered_Knight 			(4, 	CardType.ANOMALY, 	13, 		3, 		300,	""),
	Tendril_of_the_dark		 	(5, 	CardType.ANOMALY, 	11300, 		200, 	14,		""),
	No_name 					(6, 	CardType.ANOMALY, 	1, 			13, 	300,	""),
	Abstract_Beauty 			(7, 	CardType.ANOMALY, 	100, 		13, 	300,	""),
	Remanient 					(8, 	CardType.ANOMALY, 	13, 		20013, 	300,	""),
	Vessel_of_chaos 			(9, 	CardType.ANOMALY, 	150, 		13, 	300,	""),
	Soul_breaker 				(10, 	CardType.ANOMALY, 	16, 		5, 		300,	""),
	Missing_No 					(11,	CardType.ANOMALY, 	1098, 		200, 	6,		""),


	Firestorm 					(12,	CardType.FLUX, 		100, 		200, 	300,	""),
	Dimensional_Destabilizer 	(13,	CardType.FLUX, 		100, 		200, 	300,	""),
	Time_ripper 				(14,	CardType.FLUX, 		100, 		200, 	300,	""),
	Chaos_rise 					(15,	CardType.FLUX, 		100, 		200, 	300,	""),
	Primordial_energy 			(16,	CardType.FLUX, 		100, 		200, 	300,	""),
	Leyline_energizer 			(17,	CardType.FLUX, 		100, 		200, 	300,	""),
	Hellfire 					(18,	CardType.FLUX, 		100, 		200, 	300,	""),
	Slow 						(19,	CardType.FLUX, 		100, 		200, 	300,	""),
	Energy_vampire 				(20,	CardType.FLUX, 		100, 		200, 	300,	""),
	Rupture_of_soul 			(21,	CardType.FLUX, 		100, 		200, 	300,	""),
	Rebirth_of_soul 			(22,	CardType.FLUX, 		100, 		200, 	300,	""),
	Death_of_soul 				(23,	CardType.FLUX, 		100, 		200, 	300,	""),
	
	WIND						(24,	CardType.COLOSSUS,	100,		200, 	300,	""),
	AIR							(25,	CardType.COLOSSUS,	100,		200, 	300,	""),
	FIRE						(26,	CardType.COLOSSUS,	100,		200, 	300,	""),
	WATER						(27,	CardType.COLOSSUS,	100,		200, 	300,	"");

	/**
	 * 
	 */
	private int id;
	
	/**
	 * 
	 */
	private CardType group;
	
	/**
	 * 
	 */
	private double hp;
	
	/**
	 * 
	 */
	private double attack;
	
	/**
	 * 
	 */
	private double defence;
	
	/**
	 * 
	 */
	private String decription;

	/**
	 * @param id
	 * @param group
	 * @param hp
	 * @param attack
	 * @param defence
	 * @param decription
	 */
	CardName(int id, CardType group, double hp, double attack, double defence, String decription) {
		this.id = id;
		this.group = group;
		this.hp = hp;
		this.attack = attack;
		this.defence = defence;
		this.decription = decription;
	}

	/**
	 * 
	 * @return the group of the card
	 */
	public CardType getGroup() {
		return group;
	}

	/**
	 * @return the hp of the card
	 */
	public double getHp() {
		return hp;
	}

	/**
	 * @return the attack of the card
	 */
	public double getAttack() {
		return attack;
	}

	/**
	 * @return the defence of the card
	 */
	public double getDefence() {
		return defence;
	}

	/**
	 * @return the id of the card
	 */
	public int getId() {
		return id;
	}
	
	public String getDecription() {
		return decription;
	}

	/**
	 * 
	 */
	public enum CardType {
		MONSTER, ANOMALY, FLUX, COLOSSUS;
	}
}
