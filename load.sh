#!/bin/bash


for (( i=1;i<1000;i++ )); do
	curl -S "http://192.168.49.2:30001"  >>"laodlog.log" 2>&1  &

done

wait
echo "done"

