.386P

.model flat
extern _ReadConsoleA@20: near
extern _GetStdHandle@4: near

.data

;For readConsole
inputHandle					dword	?
readBuffer					dword	1024	DUP(00h)
charsReadFromConsole		dd		?
numCharToRead				dword	7

.code

_read PROC near
	push	ebp
	mov		ebp, esp
	sub		esp, 16

	;_getStdHandle(Handle)
	push	-10
	call	_GetStdHandle@4
	mov		inputHandle, eax

	;_readConsole(Handle, inputBuffer, #ofCharToRead, #ofCharRead)
	push	0
	push	offset charsReadFromConsole
	push	numCharToRead
	push	offset readBuffer
	push	inputHandle
	call	_ReadConsoleA@20 

	mov		edx, charsReadFromConsole



	mov		eax, offset [readBuffer]
	mov		esp, ebp
	pop		ebp
	ret

_read ENDP

END
