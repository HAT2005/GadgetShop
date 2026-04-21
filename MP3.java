
public class MP3 extends Gadget
{
    private int memory;

    public MP3(String model, double price, int weight, String size, int memory)
    {
        super(model, price, weight, size);
        this.memory = memory;
    }

    public int getMemory()
    {
        return memory;
    }

    public void downloadMusic(int amount)
    {
        if (amount <= memory)
        {
            memory = memory - amount;
            System.out.println("Music downloaded successfully.");
        }
        else
        {
            System.out.println("Not enough available memory.");
        }
    }

    public void deleteMusic(int amount)
    {
        memory = memory + amount;
        System.out.println("Music deleted successfully.");
    }

    public void display()
    {
        super.display();
        System.out.println("Available memory: " + memory + "MB");
    }
}