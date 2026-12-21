#include <stdio.h>
struct Readout1 {
    char hour;
    int value;
    char seq;
};
/*
Offset   0       1       4               8       9      12
         +-------+-------+---------------+-------+-------+
Memory:  | hour  | Padding |    value    |  seq  |Padding|
         +-------+-------+---------------+-------+-------+
Size:      1 byte  3 bytes    4 bytes      1 byte  3 bytes
*/

struct Readout2 {
    int value;
    char hour;
    char seq;
};
/*

Offset   0               4       5       6       8
         +---------------+-------+-------+-------+
Memory:  |     value     | hour  |  seq  |Padding|
         +---------------+-------+-------+-------+
Size:       4 bytes       1 byte  1 byte  2 bytes
*/
int main(){
    printf("\n size of Readout1 %d",sizeof(Readout1));
    printf("\n size of Readout2 %d\n",sizeof(Readout2));
}
/*
 size of Readout1 12
 size of Readout2 8

*/