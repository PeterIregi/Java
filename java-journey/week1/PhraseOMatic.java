public class PhraseOMatic {
    public static void main(String[] args){
        //make three sets of words to chose from .Add your own!
        String[] wordListOne = {"agnostic", "opinionated", "voice activated", "haptically driven", "extensible", "reactive", "agent based", "functional", "AI enabled", "strongly typed"};
        String[] wordListTwo = {"loosley coupled", "six sigma", "asynchronous", "event", "event driven", "pub sub", "IoT", "cloud native", "service oriented", "containerized", "serverless", "n-tier", "distributed ledger"};
        String[] wordListThree = {"framework", "library", "DSL", "REST API", "repository", "pipeline","service mesh", "architecture","perspective","design","orientation"};
        String[] wordListFour = {"CDj", "pioneer", "track", "playlist", "cue points", "reverb", "transition", "echo", "pool", "mmixer", "beats", "kicks", "loops", "effects", };


        //find out how many words are in each list

        int oneLength = wordListOne.length;
        int twoLength = wordListTwo.length;
        int threeLength = wordListThree.length;
        int fourLength = wordListFour.length;


        //generate three random numbers

        int rand1 = (int) (Math.random()*oneLength);
        int rand2 = (int)(Math.random()*twoLength);
        int rand3 = (int) (Math.random()*threeLength);
        int rand4 = (int) (Math.random() *fourLength);

        //now build a phrase

        String phrase = wordListOne[rand1]+" "+ wordListTwo[rand2]+" "+wordListThree[rand3]+" "+wordListFour[rand4];

        //print out the phrase

        System.out.println("What we need is a "+phrase);
    }
    
}
