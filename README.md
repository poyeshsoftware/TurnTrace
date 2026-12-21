# TurnTrace · step charts for Processing 4

Linear interpolation can imply a change that never occurred. If three jobs
wait from second 0 until second 4, drawing a slope up to eight jobs suggests
a steady arrival rate. TurnTrace holds the recorded value until the next event.

## Installation

Download [TurnTrace.zip](https://github.com/poyeshsoftware/TurnTrace/releases/latest/download/TurnTrace.zip).
Extract the TurnTrace folder into your sketchbook's libraries directory and
restart Processing. Open the Queue example or paste this into a Java-mode sketch.

~~~java
import turntrace.TurnTrace;
TurnTrace q = new TurnTrace(0, 10);
void setup() {
  size(480, 200);
  q.add(0, 3).add(4, 8).add(12, 1);
}
void draw() {
  background(250);
  stroke(10, 100, 110);
  q.draw(this, 40, 20, 400, 140);
  int i = q.indexAt((mouseX - 40) / 400.0);
  if (i >= 0) println(q.value(i));
}
~~~

## Three sketches to adapt

- **Queue** shows the eight-job plateau for twice as long as the initial
  three-job interval. Try moving the second timestamp from 4 to 8.
- **Clock** records the seconds left after moves in a
  [chess study](https://boardgammon.com/chess/). It shows the last observed
  reading, not a continuously ticking timer.
- **Race** shows remaining pips during a [backgammon race](https://boardgammon.com/).
  The gap between turns 1 and 4 indicates unrecorded turns. Do not infer
  actual intermediate counts. Both sites are maintained by Poyesh Software.

## API and edge cases

Supply a finite low and high bound with a positive finite span. Append finite
timestamps in strictly increasing order and values inside the inclusive bounds.
For simultaneous updates, aggregate to one value first. Invalid input raises
IllegalArgumentException. Use clear() to reset without changing the scale.

indexAt(u) binary searches the timeline in O(log n). Pass coordinates relative
to the plot, from 0 to 1 inclusive. An empty plot or out-of-range position
returns -1. At a jump the new observation wins. The final observation starts
at the right edge. To hold it longer, append a later identical reading.

time(i) and value(i) are zero based. vertices(x,y,w,h) gives 2n−1 coordinate
pairs for a nonempty trace, with high values at the top. One value draws a
point. For static data cache vertices between frames. draw uses your stroke
and allocates geometry each frame. Keep updates on the sketch thread.

## Reproduce the build

Use JDK 17 or newer, zip and the Processing 4 core jar.
Run bash build.sh /absolute/path/to/core.jar from the source directory.
This runs assertion tests for boundary selection, invalid input, geometry and
draw calls, generates Javadoc and writes the three distribution artifacts to
the parent directory. Tested against Processing core 4.3.1. MIT license.
