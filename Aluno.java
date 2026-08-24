public class Aluno extends Usuario
{
    private double av1;
    private double av2;
    
    public Aluno(int mat, String nom, String log, String sen)
    {
        super(mat, nom, log, sen);
    }
    
    public double getAv1()
    {
        return av1;
    }
    
    public double getAv2()
    {
        return av2;
    }
    
    public void setAv1(double notaAv1)
    {
        this.av1 = notaAv1;
    }
    
    public void setAv2(double notaAv2)
    {
        this.av2 = notaAv2;
    }
}