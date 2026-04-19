
public class Generic<T> {
private T atributeT1;
private T atributeT2;

public Generic() {
	super();
	this.atributeT1=null;
	this.atributeT2=null;
}
public Generic(T atributeT1) {
	super();
	
	
	
	
	this.atributeT1 = atributeT1;
}
public Generic(T atributeT1, T atributeT2) {
	super();
	this.atributeT1 = atributeT1;
	this.atributeT2 = atributeT2;
}

public T getatributeT1() {
	return this.atributeT1;
}
public void setAtributeT1(T atributo) {
	this.atributeT1=atributo;
}
public T getatributeT2() {
	return this.atributeT2;
}
public T setatributeT2() {
	return this.atributeT2;
}

@Override
public String toString() {
	return "Generic [atributeT1=" + atributeT1 + ", atributeT2=" + atributeT2 + "]";
}

}
