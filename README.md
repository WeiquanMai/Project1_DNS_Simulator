# Project1_DNS_Simulator
September 24, 2025 CSC-242 Data Structures and Algorithms

A browser (e.g., Firefox, Chrome, Safari, Opera, etc.) fetches a webpage by resolving the URL
to an IP address, connecting to the webserver at that IP address, and issuing a GET request.
Since a majority of this work happens over the internet (a comparatively slow medium), a
cache (a Gixed size data structure) is used to speed up the process. There are two caches in
used in your browser a DNS Cache for speeding up the resolution of URLs to IP addresses and
a webpage cache for speeding up GET requests. In this project, we will focus on the DNS cache.
The operation of a cache data structure is straightforward. Before performing a potential
URL resolution, you check the cache to see if you already know the IP address, if you do
(called a cache hit) you simply return the IP address and forgo the expensive request (which
must be sent out over the internet). In the case that the URL resolution is not in the cache,
called a cache miss, the DNS server must be consulted; the resulting resolution information
is then added to the cache. Since the cache is of Gixed size, you can’t just add without bound.
Therefore, if the cache is full when trying to add a new resolution, the oldest entry in the
cache is removed and the space is used to store the new entry. This is called the Least Recently
Used (LRU) replacement policy. More details will be provided in the description of Phase I.
In this project you will simulate the operation of LRU DNS cache by implementing an
array based cache and determining the cache hits, cache misses, hit rate, and miss rate given
a transcript of DNS queries.
