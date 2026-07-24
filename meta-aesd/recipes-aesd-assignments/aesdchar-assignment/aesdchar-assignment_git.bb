LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=8ed1a118f474eea5e159b560c339329b"

SRC_URI = "git://git@github.com/jcraffael/assignment3-jcraffael.git;protocol=ssh;branch=main"
#file://aesdchardriver-start-stop"

# Modify these as desired
PV = "1.0+git"
SRCREV = "838eb0a544bdcfad62abb1b555e3708d80993b6f"

inherit module

S = "${WORKDIR}/git"
EXTRA_OEMAKE += " -C ${STAGING_KERNEL_DIR} M=${S}/aesd-char-driver"

inherit update-rc.d
FILES:${PN} += "${bindir}/aesdchar_load \
${bindir}/aesdchar_unload \
${sysconfdir}/init.d/aesdchardriver-start-stop"
INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "aesdchardriver-start-stop"

do_install:append () {
#rm -rf ${D}/lib/modules/${KERNEL_VERSION}/build
#rm -rf ${D}/lib/modules/${KERNEL_VERSION}/source

#rm -f ${D}/lib/modules/${KERNEL_VERSION}/modules.builtin
#rm -f ${D}/lib/modules/${KERNEL_VERSION}/modules.builtin.modinfo
#rm -f ${D}/lib/modules/${KERNEL_VERSION}/modules.orde

install -d ${D}${sysconfdir}/init.d
install -m 0755 ${S}/aesd-char-driver/aesdchardriver-start-stop ${D}${sysconfdir}/init.d/aesdchardriver-start-stop
install -d ${D}${bindir}
install -m 0755 ${S}/aesd-char-driver/aesdchar_load ${D}${bindir}/aesdchar_load
install -m 0755 ${S}/aesd-char-driver/aesdchar_unload ${D}${bindir}/aesdchar_unload
}
