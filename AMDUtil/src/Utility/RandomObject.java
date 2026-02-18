package Utility;

import java.util.Objects;

public class RandomObject {

    private final String epicName;
    private final Double magicValue;
    private final Boolean state;
    private final String stateType;

    /**
     * Creates a RandomObject with random string, random decimal value and a random boolean
     * @param epicName Any String, left blank for random epic name
     * @param magicValue Any number, set null for random magic value
     * @param state Declares a true/false state, null for random arcane status
     */

    public RandomObject(String epicName, Double magicValue, Boolean state) {

        if(epicName == null || epicName.isBlank())
            this.epicName = setDefaultName();
        else this.epicName = epicName;

//        if(magicValue == null)
//            this.magicValue = setDefaultValue();
//        else this.magicValue = magicValue;
        this.magicValue = Objects.requireNonNullElseGet(magicValue, this::setDefaultValue);
        //Alternativa ofrecida por el compilador, utiliza el metodo requireNonNullElseGet de la clase Objects,
        // Este metodo se asegura que el objeto del primer argumento NO SEA NULO, si el objeto es nulo, le asigna el valor declarado en el segundo parametro.

        if(state == null)
            this.state = RandomGenerator.genRandomBoolean();
        else this.state = state;

        if(this.state)
            stateType = setDefaultGoodStatus();
        else stateType = setDefaultBadStatus();
    }

    //SET DEFAULT VALUES
    private String setDefaultName(){
        String[] objects = {
                "Table of the King", "Chair of Eternal Rest", "Lamp of Guiding Light", "Spoon of Endless Feasts",
                "Fork of the Mighty Banquet", "Knife of the Shadow Assassin", "Plate of the Golden Feast", "Cup of Infinite Refreshment",
                "Bottle of Eternal Potions", "Book of Forbidden Knowledge", "Pencil of Arcane Inscriptions", "Pen of Destiny",
                "Eraser of Past Mistakes", "Notebook of Ancient Secrets", "Backpack of the Wanderer", "Clock of Time Manipulation",
                "Mirror of Lost Souls", "Glasses of True Vision", "Phone of Infinite Calls", "Keyboard of the Code Master",
                "Mouse of Lightning Reflexes", "Monitor of Celestial Visions", "Television of Forgotten Legends", "Remote of Control Over Fate",
                "Speaker of Thunderous Echoes", "Headphones of Sonic Bliss", "Microphone of the Voice of Gods", "Camera of Captured Souls",
                "Battery of Unlimited Power", "Charger of Revitalization", "Pillow of Dream Weaving", "Blanket of Eternal Warmth",
                "Bed of Restful Slumber", "Couch of Royal Comfort", "Curtain of Hidden Mysteries", "Carpet of Flying Journeys",
                "Door of Dimensional Portals", "Window of Foresight", "Shelf of Sacred Tomes", "Cabinet of Sealed Relics",
                "Refrigerator of Frozen Time", "Microwave of Instant Concoctions", "Toaster of Fiery Awakening", "Oven of the Fire Titan",
                "Blender of Alchemical Mixtures", "Fan of the Northern Winds", "Washing Machine of Purity", "Iron of Unbreakable Armor",
                "Broom of the Witch's Flight", "Mop of the Cleansing Ritual", "Trashcan of Forgotten Dreams", "Scissors of Fate",
                "Stapler of Unbreakable Bonds", "Tape of the Timeless Fix", "Ruler of Precise Judgement", "Calculator of Infinite Equations",
                "Envelope of Secret Messages", "Brush of the Master Painter", "Comb of Regal Elegance", "Toothbrush of Radiant Smiles",
                "Towel of Sacred Drying", "Soap of Absolute Purity", "Shampoo of Celestial Fragrance", "Conditioner of Mystic Smoothness",
                "Lotion of Eternal Beauty", "Deodorant of Divine Scent", "Razor of the Shadow Duelist", "Mirror of Parallel Realities",
                "Sunglasses of the Midnight Wanderer", "Hat of the Wise Sage", "Jacket of the Storm Rider", "Shirt of the Noble Warrior",
                "Pants of the Swift Nomad", "Shoes of the Speedster", "Socks of the Cloud Walker", "Gloves of the Silent Assassin",
                "Umbrella of the Sky Guardian", "Bag of Holding", "Wallet of Endless Wealth", "Keys of the Forgotten Temple",
                "Lighter of Eternal Flame", "Matchbox of the Phoenix", "Candle of Everlasting Light", "Flashlight of the Shadow Hunter",
                "Helmet of the Ancient Warrior", "Ball of the Cosmic Champion", "Bat of the Grand Slugger", "Racket of the Thunderstriker",
                "Skateboard of the Street Phantom", "Bicycle of the Wind Chaser", "Motorcycle of the Steel Knight", "Car of the Road King",
                "Truck of the Titan Carrier", "Bus of the Nomadic Tribe", "Train of Endless Journeys", "Airplane of the Sky Sovereign",
                "Boat of the Ocean Explorer", "Ship of the Storm Conqueror", "Submarine of the Abyss", "Rocket of the Starborn Pioneer"
        };

        return objects[RandomGenerator.genRandomInt(0,100)];
    }

    private String setDefaultGoodStatus() {
        String[] goodStatus = {
                "Awakened", "Enchanted", "Ignited", "Revealed", "Bound",
                "Charged", "Blessed", "Empowered", "Anchored", "Summoned",
                "Focused", "Purified", "Stabilized", "Linked", "Engaged",
                "Infused", "Activated", "Opened", "Accepted", "Radiant",
                "Touched", "Connected", "Seen", "Echoing", "Breathing",
                "Awake", "Ascended", "Guarded", "Intact", "Frozen",
                "Illuminated", "Rising", "Charged with Light", "Glowing", "Remembered",
                "Blessed by Flame", "Marked", "Accepted by the Void", "Shielded by Light", "Present",
                "Reforged", "Protected", "Whispering", "Synchronized", "Guided",
                "Echoing Through Realms", "Bound to Earth", "Chosen", "Charged by the Stars", "Embraced",
                "Still Breathing", "Woven in Fate"
        };

        return goodStatus[RandomGenerator.genRandomInt(0,50)];
    }
    private String setDefaultBadStatus() {
        String[] badStatus = {
                "Dormant", "Cursed", "Extinguished", "Hidden", "Unbound",
                "Depleted", "Forsaken", "Drained", "Untethered", "Banished",
                "Scattered", "Corrupted", "Unstable", "Severed", "Disengaged",
                "Empty", "Sealed", "Locked", "Rejected", "Darkened",
                "Untouched", "Alone", "Veiled", "Silent", "Still",
                "Asleep", "Fallen", "Exposed", "Shattered", "Melted",
                "Dimmed", "Fading", "Void-Touched", "Dulled", "Forgotten",
                "Drowned in Shadow", "Unmarked", "Shield Broken", "Pierced by Darkness", "Vanished",
                "Broken", "Vulnerable", "Mute", "Out of Sync", "Wandering",
                "Lost Between Realms", "Falling Through Void", "Abandoned", "Weakened by Time", "Cast Aside",
                "Lifeless", "Fractured in Time"
        };

        return badStatus[RandomGenerator.genRandomInt(0,50)];
    }

    private Double setDefaultValue(){
        return RandomGenerator.genRandomDouble(-9999,10000);
    }


    // A little nice try to give the object another random object, ends up disabled because it causes trouble in execution and in the moment the new RandomObject is readed
//    private RandomObject setRandomObject(){
//        if(prob < 0.5) //Evitar que el programa entre en un bucle infinito
//            return null;
//        float prob2 = RandomGenerator.genRandomFloat(0,100);
//        return prob2 <= prob ? new RandomObject("",null,RandomGenerator.genRandomBoolean(),null,prob/2) : null;
//        //Utiliza la probabilidad declarada para intentar generar un nuevo objeto random
//        // Esta probabilidad se reduce a la mitad cada que se crea un nuevo objeto
//    }

    public String toString() {
        return String.format("""
                Name: %s
                Value: %.2f
                Status: %s""",
                epicName, magicValue, stateType);
    }

    //GETTERS////////////////
    public String getEpicName() {
        return epicName;
    }
    /// Cast return value to desired type
    public Double getMagicValue() {
        return magicValue;
    }
    public String getStateType(){
        return stateType;
    }
    public boolean getState() {
        return state;
    }
    //.///////////////////////

}
