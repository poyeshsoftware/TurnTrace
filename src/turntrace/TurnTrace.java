package turntrace;
import java.util.ArrayList;
import java.util.List;
import processing.core.PApplet;

/** Step chart for timed observations. Times increase strictly, values may be negative. */
public final class TurnTrace {
  private final List<Double> times = new ArrayList<>(), values = new ArrayList<>();
  private final double low, high;
  /** Create a fixed vertical scale. Values outside this range are rejected. */
  public TurnTrace(double low, double high) {
    if (!(high > low) || !Double.isFinite(high-low)) throw new IllegalArgumentException("Invalid range");
    this.low=low; this.high=high;
  }
  /** Append one observation. The first timestamp can be zero or negative. */
  public TurnTrace add(double t, double v) {
    if(!Double.isFinite(t) || !(v>=low && v<=high) ||
      (!times.isEmpty() && (t<=times.get(size()-1) || !Double.isFinite(t-times.get(0)))))
        throw new IllegalArgumentException("Invalid time or value");
    times.add(t); values.add(v); return this;
  }
  /** Remove all observations, retaining the scale. */
  public void clear() { times.clear(); values.clear(); }
  /** Number of observations. */
  public int size() {return times.size();}
  /** Value at zero-based index. */
  public double value(int index) {return values.get(index);}
  /** Time at zero-based index. */
  public double time(int index) {return times.get(index);}
  /** Return the index active at normalized horizontal position u or -1 outside the chart. */
  public int indexAt(double u) {
    if(size()==0 || !(u>=0 && u<=1)) return -1;
    int a=0, b=size();
    while(a+1<b) {
      int mid=(a+b)>>>1;
      if(fraction(mid)<=u) a=mid; else b=mid;
    }
    return a;
  }
  private double fraction(int i) {
    return size()==1 ? 0 : (time(i)-time(0))/(time(size()-1)-time(0));
  }
  /** Return x,y vertices for a custom renderer. Consecutive pairs form the step path. */
  public float[][] vertices(float x,float y,float width,float height) {
    if(!(width>0 && height>0 && Float.isFinite(x+width) && Float.isFinite(y+height)))
      throw new IllegalArgumentException("Invalid bounds");
    float[][] points=new float[Math.max(0,2*size()-1)][2];
    for(int i=0;i<size();i++) {
      float px=x+width*(float)fraction(i);
      if(i>0) points[2*i-1]=new float[]{px,points[2*i-2][1]};
      points[2*i]=new float[]{px,y+height*(float)((high-value(i))/(high-low))};
    }
    return points;
  }
  /** Draw using the sketch's current stroke. Does not change style or transforms. */
  public void draw(PApplet app,float x,float y,float width,float height) {
    float[][] p=vertices(x,y,width,height);
    if(p.length==1) app.point(p[0][0],p[0][1]);
    for(int i=1;i<p.length;i++) app.line(p[i-1][0],p[i-1][1],p[i][0],p[i][1]);
  }
}
