# Nagios configuration for the Virtual Book Store DevOps project

Nagios Core object definitions are written in `.cfg` format, not YAML.

`virtual-book-store.cfg` defines the local Nagios host and an Apache HTTP service check using the standard `check_http` command. This matches the lab check that returned `HTTP OK` for `localhost` on port 80.

## Install

1. Copy `virtual-book-store.cfg` into the Nagios object configuration directory used by your installation.
2. Add its full path as a `cfg_file` entry in `nagios.cfg` if it is not already included.
3. Validate the configuration using your installation's actual `nagios.cfg` path, for example:

```bash
sudo nagios -v /usr/local/nagios/etc/nagios.cfg
```

4. If validation succeeds, reload/restart the Nagios service using the service name configured on your Ubuntu VM.

## Important

This configuration checks Apache on the Nagios machine (127.0.0.1:80). It does not claim that the Windows application endpoint on port 9090 is monitored. Add a separate remote application check only after confirming network reachability and testing that check from the Nagios VM.
