import pandas as pd
import numpy as np
s1 = pd.Series([7.3, -2.5, 3.4, 1.5], index=["a", "c", "d", "e"])
s2 = pd.Series([-2.1, 3.6, -1.5, 4, 3.1], index=["a", "c", "e", "f", "g"])
print(s1)
print("------------------")
print(s2)
print("------------------")
print(s1+s2)
print("------------------")
df1 = pd.DataFrame(np.arange(9.).reshape((3, 3)), columns=list("bcd"),                  
                    index=["Ohio", "Texas", "Colorado"])
df2 = pd.DataFrame(np.arange(12.).reshape((4, 3)), columns=list("bde"),
                    index=["Utah", "Ohio", "Texas", "Oregon"])
print(df1)
print("------------------")
print(df2)
print("------------------")
print(df1+df2)
"""
a    7.3
c   -2.5
d    3.4
e    1.5
dtype: float64
------------------
a   -2.1
c    3.6
e   -1.5
f    4.0
g    3.1
dtype: float64
------------------
a    5.2
c    1.1
d    NaN
e    0.0
f    NaN
g    NaN
dtype: float64
------------------
            b    c    d
Ohio      0.0  1.0  2.0
Texas     3.0  4.0  5.0
Colorado  6.0  7.0  8.0
------------------
          b     d     e
Utah    0.0   1.0   2.0
Ohio    3.0   4.0   5.0
Texas   6.0   7.0   8.0
Oregon  9.0  10.0  11.0
------------------
            b   c     d   e
Colorado  NaN NaN   NaN NaN
Ohio      3.0 NaN   6.0 NaN
Oregon    NaN NaN   NaN NaN
Texas     9.0 NaN  12.0 NaN
Utah      NaN NaN   NaN NaN

"""