import numpy as np
import pandas as pd

def f1(x):
    return x.max() - x.min()

frame = pd.DataFrame(np.random.standard_normal((4,3)),
                     columns=list("bde"),
                     index= ["Utah", "Ohio", "Texas", "Oregon"])

print(frame)
print("---------------")
print(np.abs(frame))
print("---------------")
frame2 = frame.apply(f1)
print(frame2)
print("---------------")

"""
               b         d         e
Utah    0.015834  1.394098  0.161009
Ohio    1.374878  0.116775  0.105437
Texas  -1.484489  3.016681  0.088450
Oregon -1.082331  0.096166 -1.127467
---------------
               b         d         e
Utah    0.015834  1.394098  0.161009
Ohio    1.374878  0.116775  0.105437
Texas   1.484489  3.016681  0.088450
Oregon  1.082331  0.096166  1.127467
---------------
b    2.859367
d    2.920515
e    1.288476
dtype: float64
---------------

"""