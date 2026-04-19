public class Generic<T,V> {
    private T atributeT1;
    private T atributeT2;
    private V atributeT3;

    public Generic() {
        this.atributeT1 = null;
        this.atributeT2 = null;
        this.atributeT3=null;
    }

    public Generic(T atributeT1, T atributeT2,V atributeT3) {
        this.atributeT1 = atributeT1;
        this.atributeT2 = atributeT2;
        this.atributeT3 = atributeT3;
    }

    public T getatributeT1() {
        return atributeT1;
    }

    public void setAtributeT1(T atributo) {
        this.atributeT1 = atributo;
    }

    public T getatributeT2() {
        return atributeT2;
    }

    public void setAtributeT2(T atributo) {
        this.atributeT2 = atributo;
    }
    public V getatribute3() {
    	return atributeT3;
    }
    public void setatributeT3(V atributo) {
    	this.atributeT3=atributo;
    }

	@Override
	public String toString() {
		return "Generic [atributeT1=" + atributeT1 + ", atributeT2=" + atributeT2 + ", atributeT3=" + atributeT3 + "]";
	}
    
}
   