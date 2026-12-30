import numpy as np
import pandas as pd

def f1(x):
    return x.max() - x.min()
def f2(x):
    return pd.Series([x.min(), x.max()], index=["min", "max"])

frame = pd.DataFrame(np.random.standard_normal((4,3)),
                     columns=list("bde"),
                     index= ["Utah", "Ohio", "Texas", "Oregon"])

print(frame)
print("---------------")
frame2 = frame.apply(f1, axis="columns") #keep columns active;do across rows
print(frame2)
print("---------------")
frame3 = frame.apply(f2)
print(frame3)
"""
               b         d         e
Utah   -1.874038  0.131295 -1.528754
Ohio    0.593207 -0.270899  2.696521
Texas  -0.829004 -2.852381  0.022219
Oregon -1.766668  1.735139 -1.303603
---------------
Utah      2.005333
Ohio      2.967420
Texas     2.874599
Oregon    3.501807
dtype: float64
---------------
            b         d         e
min -1.874038 -2.852381 -1.528754
max  0.593207  1.735139  2.696521


"""