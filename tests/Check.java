import turntrace.TurnTrace;
import processing.core.PApplet;
public class Check extends PApplet {
  int n;
  public void line(float a,float b,float c,float d){n++;}
  public static void main(String[] args) {
    TurnTrace t=new TurnTrace(-1,1);
    assert t.indexAt(0)==-1;
    t.add(0,-1);
    assert t.indexAt(.5)==0;
    t.add(2,1).add(8,0);
    assert t.indexAt(.249)==0 && t.indexAt(.25)==1 && t.indexAt(1)==2;
    assert t.indexAt(Double.NaN)==-1;
    float[][] p=t.vertices(10,20,80,40);
    assert p.length==5 && p[1][0]==30 && p[1][1]==60 && p[2][1]==20 && p[4][1]==40;
    Check c=new Check(); t.draw(c,0,0,100,100); assert c.n==4;
    try{t.add(8,1);throw new Error();}catch(IllegalArgumentException expected){}
    try{t.add(9,2);throw new Error();}catch(IllegalArgumentException expected){}
    t.clear(); assert t.size()==0;
  }
}
