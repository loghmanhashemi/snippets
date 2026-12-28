import pandas as pd
import numpy as np
frame = pd.DataFrame(np.arange(12.).reshape((4, 3)),
                    columns=list("bde"),
                    index=["Utah", "Ohio", "Texas", "Oregon"])
print(frame)
print("----------------")
series = frame.iloc[0]
print(series)
print("----------------")
series2 = pd.Series(np.arange(3), index=["b", "e", "f"])
print(series2)
print("----------------")
print(frame + series2)
"""
         b     d     e
Utah    0.0   1.0   2.0
Ohio    3.0   4.0   5.0
Texas   6.0   7.0   8.0
Oregon  9.0  10.0  11.0
----------------
b    0.0
d    1.0
e    2.0
Name: Utah, dtype: float64
----------------
b    0
e    1
f    2
dtype: int64
----------------
          b   d     e   f
Utah    0.0 NaN   3.0 NaN
Ohio    3.0 NaN   6.0 NaN
Texas   6.0 NaN   9.0 NaN
Oregon  9.0 NaN  12.0 NaN

"""