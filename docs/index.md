dd-vault-catalog-cli
======================

Provides the `vault-catalog` command to interact with `dd-vault-catalog` service via its [REST API]{:target=_blank}.

SYNOPSIS
--------

```bash
# Datasets
vault-catalog add-dataset [ -n <nbn> ] <json-file>
vault-catalog delete-dataset <nbn>

# Version exports
vault-catalog create-skeleton-record -n <nbn> [ -r <ocfl-storage-root> ] \
    -v <ocfl-object-version-number> -b <bag-id> [ -c <creation-timestamp> ]
vault-catalog delete-version-export [ -f ] <nbn> <ocfl-object-version-number>
vault-catalog get-unconfirmed-version-exports [ -l <limit> ] [ -o <offset> ]
vault-catalog set-archived-timestamp -n <nbn> -v <ocfl-object-version-number> \
    -a <archived-timestamp>
```

Use `vault-catalog <subcommand> --help` for more information on a subcommand.

### Deleting

Deleting datasets and version exports is disabled by default; it must be enabled in the configuration of the `dd-vault-catalog` service. Before deleting
any records, the service writes an SQL script that restores them. The `delete-dataset` and `delete-version-export` commands print the path of this
script (on the server) to stdout. To undo the deletion, run the script against the database of the service, as the database user of the service (see the documentation of `dd-vault-catalog`).

[REST API]: {{ vault_catalog_api }}

