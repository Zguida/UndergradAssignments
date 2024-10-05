.386P
.model flat
extern _WriteConsoleA@20: near
extern _GetStdHandle@4: near


;_write(written, #OfCharsToWrite)

.data
	
	;For writeConsole
	numCharToWrite	dword	?
	outputHandle	dword	?
	written			dword	?

.code																			
_write PROC near
	push	ebp
	mov		ebp, esp

	mov		ecx, [ebp+8]

	mov		edi, ecx
	mov		esi, 0
	mov		edx, 0

	_counter:
		mov		dl, [ecx]
		cmp		edx, esi
		je		_cont

		inc		ecx
		inc		numCharToWrite
		jmp		_counter

	_cont:

	mov		edx, numCharToWrite

	;_getStdHandle(Handle)
	push	-11
	call	_GetStdHandle@4
	mov		outputHandle, eax

	;_writeConsole(Handle, outputBuffer, #charsToWrite, #ofCharsWritten, 0)
	push	0
	push	offset written
	push	edx
	push	edi
	push	outputHandle
	call	_WriteConsoleA@20

	mov		numCharToWrite, 0
	mov		esp, ebp
	pop		ebp
	ret		4

_write ENDP


END