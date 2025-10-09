public class GatoDeLaCalle extends Gato{
	private int NumeroDePeleas;

	public void pelear(){
		this.NumeroDePeleas++;
	}
	public GatoDeLaCalle(){
		this.color = "negro";
		this.edad = 1;
		this.numeroDeBigotes=0;
		this.numeroDePeleas=0;
	}
	public GatoDeLaCalle( String a,int b,int c,int d){
		this.color = a;
		this.edad = b;
		this.numeroDePeleas = c;
		this.numeroDeBigotes = d;
	}
}
