import turntrace.TurnTrace;
TurnTrace trace = new TurnTrace(0, 10);
void setup() {
  size(680, 300);
  trace.add(0, 3);
  trace.add(4, 8);
  trace.add(12, 1);
}
void draw() {
  background(19,35,52);
  stroke(86,222,193);
  strokeWeight(3);
  trace.draw(this,40,40,600,200);
  int i = trace.indexAt((mouseX-40)/600.0);
  if (i>=0) {
    stroke(255,176,77);
    line(mouseX,40,mouseX,240);
    fill(255);
    text("Queue at " + trace.time(i) + ": " + trace.value(i),40,275);
  }
}
