package Utility;

public class RandomPerson {

    private final String name;
    private final String surnames;
    private final int age;
    private final float salary;
    private final Boolean sickness;
    private final RandomObject item;
    private final RandomPerson child;
    private final int childProb;

    public RandomPerson(String name, String surnames, int age, float salary,
                        Boolean sickness, int childProb) {
        if (name.isBlank())
            this.name = namesList[RandomGenerator.genRandomInt(0,100)];
        else this.name = name;

        if (surnames.isBlank())
            this.surnames = surnamesList[RandomGenerator.genRandomInt(0,100)];
        else this.surnames = surnames;

        if(age<0 || age > 150)
            this.age = defaultAge();
        else this.age = age;

        if(salary<0)
            this.salary = defaultSalary();
        else this.salary = salary;

        if(sickness==null)
            this.sickness = defaultSickness();
        else this.sickness = sickness;

        this.item = defaultItem();

        if(childProb > 100)
            this.childProb = 100;
        else this.childProb = Math.max(childProb, 0);
        // .max(); regresa el valor mayor entre el (int1, int2).

        this.child = defaultChildren();
    }

    //SET DEFAULT VALUES///////////////////////////////
    private final String[] namesList = {
            "John", "Emily", "Michael", "Sarah", "David", "Jessica", "Daniel", "Ashley", "James", "Amanda",
            "Robert", "Jennifer", "William", "Elizabeth", "Joseph", "Linda", "Charles", "Barbara", "Thomas", "Susan",
            "Christopher", "Margaret", "Matthew", "Karen", "Anthony", "Nancy", "Mark", "Lisa", "Donald", "Betty",
            "Steven", "Dorothy", "Paul", "Sandra", "Andrew", "Kimberly", "Joshua", "Donna", "Kevin", "Carol",
            "Brian", "Michelle", "George", "Emily", "Edward", "Helen", "Ronald", "Deborah", "Timothy", "Laura",
            "Jason", "Cynthia", "Jeffrey", "Kathleen", "Ryan", "Amy", "Jacob", "Shirley", "Gary", "Angela",
            "Nicholas", "Melissa", "Eric", "Brenda", "Stephen", "Pamela", "Jonathan", "Emma", "Larry", "Katherine",
            "Justin", "Nicole", "Scott", "Christine", "Brandon", "Marie", "Benjamin", "Janet", "Samuel", "Catherine",
            "Gregory", "Frances", "Frank", "Ann", "Raymond", "Diana", "Patrick", "Alice", "Jack", "Julie",
            "Dennis", "Heather", "Jerry", "Teresa", "Tyler", "Gloria", "Aaron", "Doris", "Jose", "Rose"
    };

    private final String[] surnamesList = {
            "the Flamebearer", "of the Starlit Forest", "the Iron Sentinel", "the Whispering Wind",
            "Slayer of Shadows", "of the Silver Moon", "the Rune Keeper", "Guardian of Light",
            "the Dragonheart", "of the Crystal Peaks", "the Stormforged", "Voice of the Ancients",
            "the Undaunted", "Enchantress of Time", "the Wandering Sage", "of the Frozen Vale",
            "the Flame Wielder", "Queen of Thorns", "the Eternal Watcher", "of the Emerald Glade",
            "the Void Walker", "Priestess of Dawn", "the Thunderblade", "of the Deep Waters",
            "the Starborn", "Mistress of Mirrors", "the Ironclad Knight", "Oracle of the Sun",
            "the Iceforged", "of the Sacred Grove", "the Shadow Dancer", "Keeper of Whispers",
            "the Celestial Herald", "of the Ashen Fields", "the Spellbound", "Archer of the Skies",
            "the Flame Reaver", "Spirit of the Wild", "the Moonhowler", "of the Hidden Flame",
            "the Time Jumper", "Blade of Harmony", "the Worldshaper", "Soul of the North",
            "the Firecaller", "of the Endless Sands", "the Lightbringer", "Mistress of Storms",
            "the Night Seeker", "of the Sapphire Isles", "the Unseen Blade", "Healer of Legends",
            "the Mountain Watcher", "of the Whispering Stones", "the Rune Warrior", "Serpent of Silence",
            "the Thunderfist", "of the Lunar Veil", "the Beast Tamer", "Sentinel of Stars",
            "the Frost Warden", "Herald of Dreams", "the Earthshaker", "Keeper of Flame",
            "the Arcane Trickster", "of the Shadowed Glade", "the Truthbearer", "Fire of Hope",
            "the Nightcaller", "of the Fading Light", "the Windsworn", "Blade of Serenity",
            "the Echo Mage", "of the Forgotten Realms", "the Rift Walker", "Chanter of Peace",
            "the Radiant Knight", "Lady of Frost", "the Embermind", "Stormtouched",
            "the Wanderer King", "Light of the Hills", "the Voidshaper", "of the Crimson Sky",
            "the Battle-Singer", "Shield of Aeons", "the Ironborn", "of the Starfall Fields",
            "the Last Sentinel", "Whisperer of Flames", "the Bloodthorn", "Dreamer of the Isles",
            "the Cliff Guardian", "of the Ancient Flame", "the Skyforged", "Weaver of Songs",
            "the Mooncaller", "of the Mirror Lake", "the Duskblade", "Queen of the Deep"
    };

    private int defaultAge(){
        return RandomGenerator.genRandomInt(0,151);
    }

    //NotNull
    private Float defaultSalary(){
        return RandomGenerator.genRandomFloat(0,100000.00f);
    }
    //NotNull
    private Boolean defaultSickness(){
        return RandomGenerator.genRandomBoolean();
    }

    //NotNull, creates New...
    private RandomObject defaultItem(){
        return RandomGenerator.genRandomObject();
    }
    //Nullable
    private RandomPerson defaultChildren(){
        int minAge = 17;
        if(age > minAge && childProb > RandomGenerator.genRandomInt(0,101))
            return new RandomPerson("","", RandomGenerator.genRandomInt(0,age-minAge-1),-1,null,this.childProb /2);
        else return null;
    }

    @Override
    public String toString() {
        return String.format("""
                Name: %s %s
                Age: %d
                Salary: $%.2f/month
                Sickness: %b
                Item: %s
                Children: %s""",
                this.name, this.surnames, this.age, this.salary,
                this.sickness, this.item.getEpicName(),
                child != null ? child.getFullName() : "Nope" );
    }

    //GETTERS/////////////////////////
    public String getName() {
        return name;
    }

    public String getSurnames() {
        return surnames;
    }

    public String getFullName(){
        return String.format("%s %s", name, surnames);
    }

    public int getAge() {
        return age;
    }

    public float getSalary() {
        return salary;
    }

    public Boolean getSickness() {
        return sickness;
    }

    public RandomObject getItem() {
        return item;
    }

    public RandomPerson getChild() {
        return child;
    }
}
