import pandas as pd
import numpy as np
df1 = pd.DataFrame({"A": [1, 2]}) # df made by map
df2 = pd.DataFrame({"B": [1, 2]})
print(df1)
print("----------")
print(df2)
print("----------")
print(df1+df2)
"""
   A
0  1
1  2
----------
   B
0  1
1  2
----------
    A   B
0 NaN NaN
1 NaN NaN

"""