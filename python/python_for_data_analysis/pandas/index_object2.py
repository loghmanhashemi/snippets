import numpy as np
import pandas as pd
populations = {"Ohio": {2000: 1.5, 2001: 1.7, 2002: 3.6},"Nevada": {2001: 2.4, 2002: 2.9}}
frame3 = pd.DataFrame(populations)
print(frame3)
print(2003 in frame3.index)
#Unlike Python sets, a pandas Index can contain duplicate labels:
print(pd.Index(["foo", "foo", "bar", "bar"]))
"""
      Ohio  Nevada
2000   1.5     NaN
2001   1.7     2.4
2002   3.6     2.9
False
Index(['foo', 'foo', 'bar', 'bar'], dtype='object')

"""