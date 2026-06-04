class Cricket
{
    public void bowler()
    {
        System.out.println("Bowling");
    }
    class Bat
    {
        public void batsman()
        {
            System.out.println("Batting");
        }
    }
}
class Football
{
    public void defender()
    {
        System.err.println("Defence");
    }
    class Ball
    {
        public void striker()
        {
            System.out.println("Goal");
        }
    }
}
public class Innerclass
{
    public static void main(String[] args)
    {
        Cricket obj = new Cricket();
        obj.bowler();

        //obj.batsman(); This doesnt work .. we have to try other things

        Cricket.Bat obj1 = obj.new Bat();
        obj1.batsman();

        Football objj = new Football();
        objj.defender();
        
        //objj.striker(); Also dont work

        Football.Ball objj1 = objj.new Ball();
        objj1.striker();
    }
}
